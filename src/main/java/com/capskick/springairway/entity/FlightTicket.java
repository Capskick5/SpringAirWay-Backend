package com.capskick.springairway.entity;

import jakarta.persistence.*;
import lombok.Data;
import lombok.Getter;
import lombok.Setter;

import java.math.BigDecimal;
import java.util.Set;
@Getter
@Setter
@Entity
public class FlightTicket {
    @Id @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long ticketId;

    @ManyToOne @JoinColumn(name = "passenger_id", nullable = false)
    private Passenger passenger;

    @ManyToOne @JoinColumn(name = "flight_id", nullable = false)
    private Flight flight;

    @ManyToOne @JoinColumn(name = "seat_class_id", nullable = false)
    private SeatClass seatClass;

    private String seatNumber;
    private BigDecimal price;

    @OneToMany(mappedBy = "ticket", cascade = CascadeType.ALL)
    private Set<PurchasedService> purchasedServices;
}