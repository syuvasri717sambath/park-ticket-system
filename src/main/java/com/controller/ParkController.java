package com.park.controller;

import com.park.model.Ticket;
import com.park.repository.TicketRepository;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

@Controller
public class ParkController {

    private final TicketRepository ticketRepository;

    public ParkController(TicketRepository ticketRepository) {
        this.ticketRepository = ticketRepository;
    }

    @GetMapping("/")
    public String loginPage() {
        return "login";
    }

    @PostMapping("/login")
    public String handleLogin(@RequestParam String username, @RequestParam String password, Model model) {
        if ("admin".equals(username) && "admin123".equals(password)) {
            return "redirect:/dashboard";
        }
        model.addAttribute("error", "Invalid username or password");
        return "login";
    }

    @GetMapping("/dashboard")
    public String dashboard(Model model) {
        long indianCount = ticketRepository.countByTicketType("Indian");
        long foreignCount = ticketRepository.countByTicketType("Foreigner");
        
        model.addAttribute("indianCount", indianCount);
        model.addAttribute("foreignCount", foreignCount);
        return "dashboard";
    }

    @GetMapping("/add-ticket")
    public String addTicketPage(Model model) {
        model.addAttribute("ticket", new Ticket());
        return "add-ticket";
    }

    @PostMapping("/save-ticket")
    public String saveTicket(@ModelAttribute Ticket ticket, Model model) {
        double adultRate = ticket.getTicketType().equalsIgnoreCase("Indian") ? 100.0 : 500.0;
        double childRate = ticket.getTicketType().equalsIgnoreCase("Indian") ? 50.0 : 250.0;
        
        double total = (ticket.getNoAdult() * adultRate) + (ticket.getNoChildren() * childRate);
        ticket.setTotalPrice(total);
        
        Ticket savedTicket = ticketRepository.save(ticket);
        model.addAttribute("ticket", savedTicket);
        return "receipt"; // Shows receipt.html
    }

    @GetMapping("/tickets")
    public String viewTickets(Model model) {
        model.addAttribute("tickets", ticketRepository.findAll());
        return "history"; // Shows history.html
    }

    @GetMapping("/delete-ticket/{id}")
    public String deleteTicket(@PathVariable Long id) {
        ticketRepository.deleteById(id);
        return "redirect:/tickets";
    }

    @GetMapping("/search")
    public String searchPage(@RequestParam(value = "query", required = false) String query, Model model) {
        if (query != null && !query.isEmpty()) {
            model.addAttribute("tickets", ticketRepository.findByVisitorNameContainingIgnoreCase(query));
        }
        return "search";
    }
}