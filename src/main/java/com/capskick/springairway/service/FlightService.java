package com.capskick.springairway.service;

import com.capskick.springairway.dto.FlightDTO;
import com.capskick.springairway.dto.FlightPriceDTO;
import com.capskick.springairway.entity.Flight;
import com.capskick.springairway.repository.FlightRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.List;
import java.util.stream.Collectors;

@Service
public class FlightService {

    @Autowired
    private FlightRepository flightRepository;

    public List<FlightDTO> searchFlights(String origin, String dest, LocalDate date) {
        // 1. Xác định khoảng thời gian: Từ 00:00:00 đến 23:59:59 của ngày đó
        LocalDateTime startOfDay = date.atStartOfDay();
        LocalDateTime endOfDay = date.atTime(23, 59, 59);

        // 2. Gọi Repository lấy dữ liệu thô
        List<Flight> flights = flightRepository.findFlights(origin, dest, startOfDay, endOfDay);

        // 3. Chuyển đổi Entity -> DTO (Map dữ liệu)
        return flights.stream().map(this::convertToDTO).collect(Collectors.toList());
    }

    // Hàm phụ: Chuyển đổi 1 chuyến bay sang DTO
    private FlightDTO convertToDTO(Flight flight) {
        FlightDTO dto = new FlightDTO();
        dto.setFlightId(flight.getFlightId());
        dto.setFlightNumber(flight.getFlightNumber());
        dto.setDepartureTime(flight.getDepartureTime());
        dto.setArrivalTime(flight.getArrivalTime());

        // Lấy thông tin sân bay
        dto.setOriginCode(flight.getOriginAirport().getAirportCode());
        dto.setOriginCity(flight.getOriginAirport().getCity());
        dto.setDestCode(flight.getDestAirport().getAirportCode());
        dto.setDestCity(flight.getDestAirport().getCity());

        // Lấy giá vé
        List<FlightPriceDTO> priceDTOs = flight.getPrices().stream().map(p -> {
            FlightPriceDTO pDto = new FlightPriceDTO();
            pDto.setId(p.getPriceId());
            pDto.setSeatClass(p.getSeatClass().getClassName());
            pDto.setPrice(p.getBasePrice());
            return pDto;
        }).collect(Collectors.toList());

        dto.setPrices(priceDTOs);
        return dto;
    }
}