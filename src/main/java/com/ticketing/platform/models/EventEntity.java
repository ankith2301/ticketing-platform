package com.ticketing.platform.models;

import com.ticketing.platform.models.baseModels.AuditableEntity;
import jakarta.persistence.*;
import lombok.Data;

@Entity
@Table(name = "events")
@Data
public class EventEntity extends AuditableEntity {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false, unique = true)
    private String name;

    @Column(nullable = false)
    private int availableTickets;

    @Column(nullable = false)
    private int totalTickets;

    @Version
    private Long version;
}
