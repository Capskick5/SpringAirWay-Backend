package com.capskick.springairway.dto;
import lombok.Data;
import java.math.BigDecimal;

@Data
public class FlightPriceDTO {
    private Long id;
    private String seatClass; // Ví dụ: "Economy"
    private BigDecimal price; // Ví dụ: 1500000
}