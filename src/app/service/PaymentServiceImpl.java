package app.service;

import app.model.Payment;
import app.repository.PaymentRepository;
import org.springframework.stereotype.Service;

@Service
public class PaymentServiceImpl  implements PaymentService{

private PaymentRepository repository;

    public PaymentServiceImpl(PaymentRepository repository) {
        this.repository = repository;
    }

    @Override
    public Payment getById(Long id) {
        Payment payment = repository.getById(id);
        return payment;
    }
}
