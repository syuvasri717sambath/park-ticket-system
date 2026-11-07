package com.park.repository;

import com.park.model.Ticket;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import java.util.List;

@Repository
public interface TicketRepository extends JpaRepository<Ticket, Long> {
    
    // Count tickets by type
    long countByTicketType(String ticketType);

    // Search tickets by visitor name
    List<Ticket> findByVisitorNameContainingIgnoreCase(String visitorName);
}