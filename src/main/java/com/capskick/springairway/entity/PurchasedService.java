package com.capskick.springairway.entity;

import jakarta.persistence.*;
import lombok.Data;
@Data @Entity
public class PurchasedService {
    @Id @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long purchasedServiceId;

    @ManyToOne @JoinColumn(name = "ticket_id", nullable = false)
    private FlightTicket ticket;

    @ManyToOne @JoinColumn(name = "service_id", nullable = false)
    private AncillaryService service;
}