package com.capskick.springairway.entity;

import jakarta.persistence.*;
import lombok.Data;
@Data @Entity
public class SeatClass {
    @Id @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long seatClassId;
    @Column(unique = true, nullable = false)
    private String className; // 'Economy', 'Business'
}