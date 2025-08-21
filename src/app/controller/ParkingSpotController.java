package app.controller;

import app.model.ParkingSpot;
import app.service.ParkingSpotService;
import org.springframework.stereotype.Component;

@Component
public class ParkingSpotController {
    private ParkingSpotService service;
    public ParkingSpotController(ParkingSpotService service){
        this.service = service;
    }
    public ParkingSpot getById(long id){
        return service.getById(id);
    }
}
