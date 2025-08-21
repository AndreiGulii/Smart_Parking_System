package app.repository;

import app.model.Ticket;

public interface TicketRepository {
    Ticket getById(Long id);
    void save(Ticket ticket);
}
