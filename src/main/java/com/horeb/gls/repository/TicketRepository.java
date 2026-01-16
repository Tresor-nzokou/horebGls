package com.horeb.gls.repository;

import java.time.LocalDate;
import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import com.horeb.gls.dto.TicketCountPerDayDTO;
import com.horeb.gls.model.Ticket;

public interface TicketRepository extends JpaRepository<Ticket, String> {

    // Count tickets grouped by AgenceServices
    @Query("""
        SELECT ags.agenceServicesId, COUNT(t.ticketId)
        FROM AgenceServices ags
        LEFT JOIN Ticket t ON t.agenceServices = ags
        GROUP BY ags.agenceServicesId
    """)
    List<Object[]> countTicketsByAgenceServices();

    // Count tickets per day for a specific AgenceServices
    @Query("""
        SELECT new com.horeb.gls.dto.TicketCountPerDayDTO(
            CAST(FUNCTION('DATE', t.dateCreation) AS java.time.LocalDate),
            COUNT(t.ticketId)
        )
        FROM Ticket t
        WHERE t.agenceServices.agenceServicesId = :agenceServicesId
        GROUP BY FUNCTION('DATE', t.dateCreation)
    """)
    List<TicketCountPerDayDTO> countTicketsPerDayByAgenceServices(@Param("agenceServicesId") String agenceServicesId);

    // Count tickets for a specific date
    @Query("""
        SELECT new com.horeb.gls.dto.TicketCountPerDayDTO(
            CAST(FUNCTION('DATE', t.dateCreation) AS java.time.LocalDate),
            COUNT(t.ticketId)
        )
        FROM Ticket t
        WHERE t.agenceServices.agenceServicesId = :agenceServicesId
          AND FUNCTION('DATE', t.dateCreation) = :specificDate
        GROUP BY FUNCTION('DATE', t.dateCreation)
    """)
    List<TicketCountPerDayDTO> countTicketsForSpecificDate(
        @Param("agenceServicesId") String agenceServicesId,
        @Param("specificDate") LocalDate specificDate
    );
    @Query("""
            SELECT t
            FROM Ticket t
            LEFT JOIN t.client c
            WHERE c.clientId = :clientId
            """)
     List<Ticket> findTicketsByClientIdLeftJoin(@Param("clientId") String clientId);
}
