package com.ticketing.platform.models;

import com.ticketing.platform.enums.BookingStatus;
import com.ticketing.platform.models.baseModels.AuditableEntity;
import jakarta.persistence.*;
import lombok.Data;

@Entity
@Table(name = "bookings", indexes = {
        @Index(name = "idx_booking_event_user_status", columnList = "event_id,userId,status")
})
@Data
public class BookingEntity extends AuditableEntity {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false)
    private Long userId;

    @Enumerated(EnumType.STRING)
    @Column(nullable = false)
    private BookingStatus status;

    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(name = "event_id", nullable = false)
    private EventEntity event;
}
