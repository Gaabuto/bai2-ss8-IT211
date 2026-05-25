package com.example.bai2.repository;

import com.example.bai2.model.entity.Flight;
import org.springframework.data.jpa.repository.*;
import org.springframework.data.repository.query.Param;

import java.util.Optional;

public interface FlightRepository
        extends JpaRepository<Flight, Long> {

    Optional<Flight> findByFlightNumber(String flightNumber);

    @Modifying
    @Transactional
    @Query("""
        UPDATE Flight f
        SET f.availableSeats = f.availableSeats - 1
        WHERE f.flightNumber = :flightNumber
        AND f.availableSeats > 0
    """)
    int decreaseSeat(
            @Param("flightNumber")
            String flightNumber
    );
}