package app.controller;

import app.model.Ticket;
import app.service.TicketService;
import org.springframework.stereotype.Component;

@Component
public class TicketController {
    private TicketService service;

    public TicketController(TicketService service){
        this.service = service;
    }

    public Ticket getById(Long id){
        return service.getById(id);
    }
}
