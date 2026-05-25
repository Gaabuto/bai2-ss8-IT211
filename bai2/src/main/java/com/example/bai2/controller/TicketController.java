package com.example.bai2.controller;

import com.example.bai2.model.dto.BookingRequestDTO;
import com.example.bai2.service.TicketService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/tickets")
@RequiredArgsConstructor
public class TicketController {

    private final TicketService ticketService;

    @PostMapping("/book")
    public String bookTicket(

            @Valid
            @RequestBody
            BookingRequestDTO request
    ) {

        return ticketService.bookTicket(
                request.getFlightNumber(),
                request.getPassengerName()
        );
    }

    @PostMapping("/cancel/{ticketId}")
    public String cancelTicket(

            @PathVariable
            Long ticketId
    ) {

        return ticketService.cancelTicket(ticketId);
    }
}