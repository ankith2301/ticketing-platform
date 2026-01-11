package com.ticketing.platform.controllers;

import com.ticketing.platform.dtos.*;
import com.ticketing.platform.models.BookingEntity;
import com.ticketing.platform.models.EventEntity;
import com.ticketing.platform.service.TicketService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/events")
@RequiredArgsConstructor
public class EventController {
    private final TicketService ticketService;

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public CreateEventResponse create(@RequestBody CreateEventRequest req) {
        EventEntity e = ticketService.createEvent(req.getName(), req.getTickets());
        return new CreateEventResponse(e.getId(), e.getName(), e.getTotalTickets(), e.getAvailableTickets());
    }

    @PostMapping("/{eventId}/bookings")
    public BookingResponse book(@PathVariable Long eventId, @RequestBody BookTicketRequest req) {
        BookingEntity b = ticketService.bookTicket(eventId, req.getUserId());
        return new BookingResponse(b.getId(), eventId, b.getUserId(), b.getStatus().name());
    }

    @PostMapping("/{eventId}/bookings/{bookingId}/cancel")
    @ResponseStatus(HttpStatus.OK)
    public void cancel(@PathVariable Long eventId,
                       @PathVariable Long bookingId,
                       @RequestBody CancelTicketRequest req) {
        ticketService.cancelTicket(eventId, bookingId, req.getUserId());
    }
}
