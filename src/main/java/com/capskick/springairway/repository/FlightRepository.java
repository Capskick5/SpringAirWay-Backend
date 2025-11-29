package com.capskick.springairway.repository;

import com.capskick.springairway.entity.Flight;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.time.LocalDateTime;
import java.util.List;

@Repository
public interface FlightRepository extends JpaRepository<Flight, Long> {

    // Tìm chuyến bay theo Điểm đi, Điểm đến và Khoảng thời gian (trong ngày)
    @Query("SELECT f FROM Flight f WHERE f.originAirport.airportCode = :origin " +
            "AND f.destAirport.airportCode = :dest " +
            "AND f.departureTime BETWEEN :start AND :end")
    List<Flight> findFlights(
            @Param("origin") String origin,
            @Param("dest") String dest,
            @Param("start") LocalDateTime start,
            @Param("end") LocalDateTime end
    );
}