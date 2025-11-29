package com.capskick.springairway.entity;

import jakarta.persistence.*;
import lombok.Data;
import lombok.Getter;
import lombok.Setter;

import java.math.BigDecimal;
@Getter
@Setter
@Entity
@Table(uniqueConstraints = @UniqueConstraint(columnNames = {"flight_id", "seat_class_id"}))
public class FlightPrice {
    @Id @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long priceId;

    @ManyToOne @JoinColumn(name = "flight_id", nullable = false)
    private Flight flight;

    @ManyToOne @JoinColumn(name = "seat_class_id", nullable = false)
    private SeatClass seatClass;

    @Column(nullable = false)
    private BigDecimal basePrice;
}
