package com.capskick.springairway.entity;

import jakarta.persistence.*;
import lombok.Data;
import lombok.Getter;
import lombok.Setter;

import java.time.LocalDateTime;
import java.util.Set;
@Getter
@Setter
@Entity
public class Flight {
    @Id @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long flightId;
    @Column(nullable = false)
    private String flightNumber;

    @ManyToOne @JoinColumn(name = "origin_airport_code", nullable = false)
    private Airport originAirport;

    @ManyToOne @JoinColumn(name = "dest_airport_code", nullable = false)
    private Airport destAirport;

    @Column(nullable = false)
    private LocalDateTime departureTime;
    @Column(nullable = false)
    private LocalDateTime arrivalTime;

    private int availableEconomySeats;
    private int availableBusinessSeats;
    @Column(nullable = false, columnDefinition = "nvarchar(50)")
    private String status;

    @OneToMany(mappedBy = "flight")
    private Set<FlightPrice> prices;
}