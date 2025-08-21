package app.repository;

import app.model.Car;

public interface CarRepository {
    Car getById(Long id);
}
