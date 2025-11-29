package com.capskick.springairway.entity;


import jakarta.persistence.*;
import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;
import lombok.Data;
import lombok.Getter;
import lombok.Setter;

import java.util.Set;
@Getter
@Setter
@Entity
public class AppUser {
    @Id @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long userId;
    @NotBlank(message = "Email không được để trống") // Không được rỗng
    @Email(message = "Email không đúng định dạng")   // Phải là email
    @Column(unique = true, nullable = false)
    private String email;

    @NotBlank(message = "Mật khẩu không được để trống")
    @Size(min = 6, message = "Mật khẩu phải có ít nhất 6 ký tự") // Độ dài tối thiểu
    @Column(nullable = false)
    private String passwordHash;

    @NotBlank(message = "Họ tên không được để trống")
    @Column(nullable = false, columnDefinition = "nvarchar(255)")
    @Size(max = 100) // Độ dài tối đa
    private String fullName;
    private int loyaltyPoints;
    private String role; // "ROLE_USER", "ROLE_ADMIN"
    @OneToMany(mappedBy = "user")
    private Set<Booking> bookings;
}
