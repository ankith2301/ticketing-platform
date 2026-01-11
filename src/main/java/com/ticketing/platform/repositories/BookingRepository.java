package com.ticketing.platform.repositories;

import com.ticketing.platform.enums.BookingStatus;
import com.ticketing.platform.models.BookingEntity;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

public interface BookingRepository extends JpaRepository<BookingEntity, Long> {
    long countByEvent_IdAndUserIdAndStatus(Long eventId, Long userId, BookingStatus status);

    Optional<BookingEntity> findByIdAndEvent_IdAndUserId(Long bookingId, Long eventId, Long userId);
}
