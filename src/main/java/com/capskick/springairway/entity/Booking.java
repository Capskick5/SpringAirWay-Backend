package com.capskick.springairway.entity;

import jakarta.persistence.*;
import lombok.Data;
import lombok.Getter;
import lombok.Setter;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.Set;
@Getter
@Setter
@Entity
public class Booking {
    @Id @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long bookingId;
    @Column(unique = true, nullable = false)
    private String bookingCode;

    @ManyToOne @JoinColumn(name = "user_id") // Nullable cho khách vãng lai
    private AppUser user;

    @Column(nullable = false, columnDefinition = "nvarchar(255)")
    private String contactName;
    @Column(nullable = false)
    private String contactEmail;
    @Column(nullable = false)
    private String contactPhone;

    private BigDecimal totalPrice;
    private String status;
    private LocalDateTime createdAt;

    @OneToMany(mappedBy = "booking", cascade = CascadeType.ALL)
    private Set<Passenger> passengers;
}