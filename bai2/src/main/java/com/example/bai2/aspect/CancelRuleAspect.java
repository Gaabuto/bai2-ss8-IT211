package com.example.bai2.aspect;


import com.example.bai2.model.entity.Flight;
import com.example.bai2.model.entity.Ticket;
import com.example.bai2.repository.FlightRepository;
import com.example.bai2.repository.TicketRepository;
import lombok.RequiredArgsConstructor;
import org.aspectj.lang.annotation.*;
import org.springframework.stereotype.Component;

import java.time.Duration;
import java.time.LocalDateTime;

@Aspect
@Component
@RequiredArgsConstructor
public class CancelRuleAspect {

    private final TicketRepository ticketRepository;

    private final FlightRepository flightRepository;

    @Before("""
        execution(* com.example.bai2.service.TicketService.cancelTicket(..))
        && args(ticketId)
    """)
    public void checkCancelRule(Long ticketId) {

        Ticket ticket =
                ticketRepository
                        .findById(ticketId)
                        .orElseThrow(() ->
                                new RuntimeException(
                                        "Khong tim thay ticket"
                                )
                        );

        Flight flight =
                flightRepository
                        .findById(ticket.getFlightId())
                        .orElseThrow(() ->
                                new RuntimeException(
                                        "Khong tim thay flight"
                                )
                        );

        long hours =
                Duration.between(
                        LocalDateTime.now(),
                        flight.getDepartureTime()
                ).toHours();

        if (hours < 24) {

            throw new RuntimeException(
                    "Khong duoc huy ve truoc gio bay duoi 24h"
            );
        }
    }
}