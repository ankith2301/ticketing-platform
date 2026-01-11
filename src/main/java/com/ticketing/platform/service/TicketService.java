package com.ticketing.platform.service;

import com.ticketing.platform.enums.BookingStatus;
import com.ticketing.platform.errors.InvalidCancelException;
import com.ticketing.platform.errors.LimitReachedException;
import com.ticketing.platform.errors.NotFoundException;
import com.ticketing.platform.errors.SoldOutException;
import com.ticketing.platform.models.BookingEntity;
import com.ticketing.platform.models.EventEntity;
import com.ticketing.platform.repositories.BookingRepository;
import com.ticketing.platform.repositories.EventRepository;
import jakarta.transaction.Transactional;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class TicketService {

    private final EventRepository eventRepository;
    private final BookingRepository bookingRepository;

    @Transactional
    public EventEntity createEvent(String name, int tickets) {
        if (tickets < 0) throw new IllegalArgumentException("tickets must be >= 0");
        EventEntity e = new EventEntity();
        e.setName(name);
        e.setTotalTickets(tickets);
        e.setAvailableTickets(tickets);
        return eventRepository.save(e);
    }

    @Transactional
    public BookingEntity bookTicket(Long eventId, Long userId) {
        EventEntity event = eventRepository.findByIdForUpdate(eventId)
                .orElseThrow(() -> new NotFoundException("Event not found: " + eventId));

        long userConfirmed = bookingRepository.countByEvent_IdAndUserIdAndStatus(
                eventId, userId, BookingStatus.CONFIRMED);

        if (userConfirmed >= 2) {
            throw new LimitReachedException("User " + userId + " already has 2 tickets for event " + eventId);
        }

        if (event.getAvailableTickets() <= 0) {
            throw new SoldOutException("Event " + eventId + " is sold out");
        }

        event.setAvailableTickets(event.getAvailableTickets() - 1);
        eventRepository.save(event);

        BookingEntity b = new BookingEntity();
        b.setEvent(event);
        b.setUserId(userId);
        b.setStatus(BookingStatus.CONFIRMED);
        return bookingRepository.save(b);
    }

    @Transactional
    public void cancelTicket(Long eventId, Long bookingId, Long userId) {
        EventEntity event = eventRepository.findByIdForUpdate(eventId).orElseThrow(() -> new NotFoundException("Event not found: " + eventId));
        BookingEntity booking = bookingRepository.findByIdAndEvent_IdAndUserId(bookingId, eventId, userId)
                .orElseThrow(() -> new NotFoundException("Booking not found for given event/user"));
        if (booking.getStatus() == BookingStatus.CANCELLED) {
            throw new InvalidCancelException("Booking already cancelled");
        }

        booking.setStatus(BookingStatus.CANCELLED);
        bookingRepository.save(booking);
        if (event.getAvailableTickets() < event.getTotalTickets()) {
            event.setAvailableTickets(event.getAvailableTickets() + 1);
            eventRepository.save(event);
        }
    }

}
