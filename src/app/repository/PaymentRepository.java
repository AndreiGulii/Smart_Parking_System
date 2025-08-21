package app.repository;

import app.model.Payment;

public interface PaymentRepository {
    Payment getById(Long id);
    void save (Payment payment);
}
