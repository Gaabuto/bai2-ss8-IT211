package com.example.bai2.model.dto;

import jakarta.validation.constraints.NotBlank;
import lombok.Data;

@Data
public class BookingRequestDTO {

    @NotBlank(message = "Flight number khong duoc de trong")
    private String flightNumber;

    @NotBlank(message = "Passenger name khong duoc de trong")
    private String passengerName;
}