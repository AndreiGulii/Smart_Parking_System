package app.service;

import app.model.Ticket;

public interface TicketService {
    Ticket getById(Long id);
}
