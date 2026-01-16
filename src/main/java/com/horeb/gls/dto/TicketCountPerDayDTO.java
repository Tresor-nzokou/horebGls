package com.horeb.gls.dto;

import java.time.LocalDate;

public class TicketCountPerDayDTO {

    private LocalDate date;
    private Long totalTickets;

    // ✅ REQUIRED by JPQL "new"
    public TicketCountPerDayDTO(LocalDate date, Long totalTickets) {
        this.date = date;
        this.totalTickets = totalTickets;
    }

    public LocalDate getDate() {
        return date;
    }

    public Long getTotalTickets() {
        return totalTickets;
    }
}
