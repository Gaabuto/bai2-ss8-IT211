package com.example.bai2.service;


import com.example.bai2.model.entity.Flight;
import com.example.bai2.repository.FlightRepository;
import com.example.bai2.repository.TicketRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class TicketService {

    private final FlightRepository flightRepository;

    private final TicketRepository ticketRepository;

    public String bookTicket(
            String flightNumber,
            String passengerName
    ) {

        Flight flight =
                flightRepository
                        .findByFlightNumber(flightNumber)
                        .orElseThrow(() ->
                                new RuntimeException(
                                        "Khong tim thay chuyen bay"
                                )
                        );

        int updated =
                flightRepository
                        .decreaseSeat(flightNumber);

        if (updated == 0) {
            throw new RuntimeException(
                    "Chuyen bay da het ve"
            );
        }

        Ticket ticket = new Ticket();

        ticket.setPassengerName(passengerName);

        ticket.setFlightId(flight.getId());

        ticket.setStatus("BOOKED");

        ticketRepository.save(ticket);

        return "Dat ve thanh cong";
    }

    public String cancelTicket(Long ticketId) {

        Ticket ticket =
                ticketRepository
                        .findById(ticketId)
                        .orElseThrow(() ->
                                new RuntimeException(
                                        "Khong tim thay ve"
                                )
                        );

        ticket.setStatus("CANCELED");

        ticketRepository.save(ticket);

        return "Huy ve thanh cong";
    }
}