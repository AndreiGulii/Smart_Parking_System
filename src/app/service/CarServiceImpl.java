package app.service;

import app.model.Car;
import app.repository.CarRepository;
import org.springframework.stereotype.Service;

@Service
public class CarServiceImpl implements CarService {
private CarRepository repository;

    public CarServiceImpl(CarRepository repository) {
        this.repository = repository;
    }

    @Override
    public Car getById(Long id) {
        Car car=repository.getById(id);
        return car;

    }
}
