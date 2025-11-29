package com.capskick.springairway.entity;

import jakarta.persistence.*;
import lombok.Data;
import java.math.BigDecimal;
@Data @Entity
public class AncillaryService {
    @Id @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long serviceId;
    @Column(nullable = false)
    private String serviceName;
    @Column(nullable = false)
    private BigDecimal price;
}