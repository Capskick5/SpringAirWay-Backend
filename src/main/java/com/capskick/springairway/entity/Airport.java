package com.capskick.springairway.entity;

import jakarta.persistence.*;
import lombok.Data;
@Data @Entity
public class Airport {
    @Id @Column(length = 3) // Mã 3 chữ cái
    private String airportCode;
    @Column(nullable = false, columnDefinition = "nvarchar(255)")
    private String name;
    @Column(nullable = false, columnDefinition = "nvarchar(255)")
    private String city;
}