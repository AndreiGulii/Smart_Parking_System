package app.repository;

import app.model.Car;
import app.model.ParkingSpot;
import org.springframework.stereotype.Repository;

import java.util.HashMap;
import java.util.Map;
@Repository
public class ParkingSpotRepositoryMap implements ParkingSpotRepository {

    private final Map<Long, ParkingSpot> database = new HashMap<>();
    private final CarRepository carRepository;

    public ParkingSpotRepositoryMap(CarRepository carRepository) {
        this.carRepository = carRepository;
        initData();
    }

    private void initData(){
        database.put(1000L,new ParkingSpot(
                1000L,
                1,
                1,
                ParkingSpot.ParkingStatus.FREE,
                null,
                2.50
        ));
        Car car1 = carRepository.getById(1L);
        database.put(1001L, new ParkingSpot(
                1001L,
                2,
                1,
                ParkingSpot.ParkingStatus.OCCUPIED,
                car1,
                2.5
        ));
        Car car2 = carRepository.getById(2L);
        database.put(1002L, new ParkingSpot(
                1002L,
                3,
                1,
                ParkingSpot.ParkingStatus.OCCUPIED,
                car2,
                2.5

        ));
    }

    @Override
    public ParkingSpot getById(Long id) {
        return database.getOrDefault(id, null);
}
}
