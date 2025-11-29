package com.capskick.springairway.entity;

import jakarta.persistence.*;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Past;
import jakarta.validation.constraints.Size;
import lombok.Data;
import java.time.LocalDate;
import java.util.Set;
@Data @Entity
public class Passenger {
    @Id @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long passengerId;

    @ManyToOne @JoinColumn(name = "booking_id", nullable = false)
    private Booking booking;

    @NotBlank(message = "Tên không được để trống")
    @Size(max = 100)
    @Column(nullable = false, columnDefinition = "nvarchar(255)")
    private String firstName;

    @NotBlank(message = "Họ không được để trống")
    @Size(max = 100)
    @Column(nullable = false, columnDefinition = "nvarchar(255)")
    private String lastName;

    @Past(message = "Ngày sinh phải ở trong quá khứ") // Phải là một ngày trong quá khứ
    @Column(nullable = false)
    private LocalDate dob;

    @OneToMany(mappedBy = "passenger")
    private Set<FlightTicket> tickets;
}