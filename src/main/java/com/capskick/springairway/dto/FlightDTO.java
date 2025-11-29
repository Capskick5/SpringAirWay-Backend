package com.capskick.springairway.dto;
import lombok.Data;
import java.time.LocalDateTime;
import java.util.List;

@Data
public class FlightDTO {
    private Long flightId;
    private String flightNumber; // SA100
    private String originCity;   // Tp. Hồ Chí Minh
    private String originCode;   // SGN
    private String destCity;     // Hà Nội
    private String destCode;     // HAN
    private LocalDateTime departureTime;
    private LocalDateTime arrivalTime;
    private List<FlightPriceDTO> prices; // Danh sách giá vé
}