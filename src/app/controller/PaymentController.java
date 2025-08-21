package app.controller;

import app.model.Payment;
import app.service.PaymentService;
import org.springframework.stereotype.Component;

@Component
public class PaymentController {

    private PaymentService service;
    public PaymentController(PaymentService service){
        this.service = service;
    }
    public Payment getById(Long id){
        return service.getById(id);
    }
}
