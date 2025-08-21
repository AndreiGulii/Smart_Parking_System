package app.service;

import app.model.Payment;

public interface PaymentService {
    Payment getById(Long id);
}
