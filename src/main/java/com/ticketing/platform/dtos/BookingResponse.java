package com.ticketing.platform.dtos;

public class BookingResponse {
    private Long bookingId;
    private Long eventId;
    private Long userId;
    private String status;

    public BookingResponse(Long bookingId, Long eventId, Long userId, String status) {
        this.bookingId = bookingId;
        this.eventId = eventId;
        this.userId = userId;
        this.status = status;
    }

    public Long getBookingId() {
        return bookingId;
    }

    public Long getEventId() {
        return eventId;
    }

    public Long getUserId() {
        return userId;
    }

    public String getStatus() {
        return status;
    }
}
