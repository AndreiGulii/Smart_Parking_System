package app.controller;

import app.model.Car;
import app.service.CarService;
import org.springframework.stereotype.Component;

@Component
public class CarController {

    private CarService service;

    public CarController(CarService service) {
        this.service = service;
    }

    public Car getById(Long id) {
        return service.getById(id);
    }
}
