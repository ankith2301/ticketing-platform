package com.ticketing.platform.dtos;

public class CreateEventResponse {
    private Long id;
    private String name;
    private int totalTickets;
    private int availableTickets;


    public CreateEventResponse(Long id, String name, int totalTickets, int availableTickets) {
        this.id = id;
        this.name = name;
        this.totalTickets = totalTickets;
        this.availableTickets = availableTickets;
    }

    public Long getId() {
        return id;
    }

    public String getName() {
        return name;
    }

    public int getTotalTickets() {
        return totalTickets;
    }

    public int getAvailableTickets() {
        return availableTickets;
    }
}
