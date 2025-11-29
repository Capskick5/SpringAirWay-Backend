package com.capskick.springairway.controller;

import com.capskick.springairway.entity.Airport;
import com.capskick.springairway.repository.AirportRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController // 1. Đánh dấu đây là API, trả về JSON
@RequestMapping("/api/airports") // 2. Đường dẫn chung cho controller này
public class AirportController {

    @Autowired
    private AirportRepository airportRepository;

    // API: Lấy danh sách tất cả sân bay
    // URL: http://localhost:8080/api/airports
    @GetMapping
    public ResponseEntity<List<Airport>> getAllAirports() {
        List<Airport> list = airportRepository.findAll();
        return ResponseEntity.ok(list); // Trả về HTTP 200 OK + Danh sách JSON
    }
}