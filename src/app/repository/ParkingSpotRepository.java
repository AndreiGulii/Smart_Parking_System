package app.repository;

import app.model.ParkingSpot;

public interface ParkingSpotRepository {
    ParkingSpot getById(Long id);
}
