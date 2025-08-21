package app.repository;

import app.model.Car;
import org.springframework.stereotype.Repository;
import java.time.LocalDateTime;
import java.util.Map;
import java.util.HashMap;

@Repository
public class CarRepositoryMap implements CarRepository{

    private Map <Long, Car> database = new HashMap<>();

    public CarRepositoryMap(){
        initData();
    }


    private void initData(){
        database.put(1L, new Car(1L, "CUG2756", LocalDateTime.of(2025,8,21,12,33), LocalDateTime.of(2025,8,21,18,12)));
        database.put(2L, new Car(2L, "CTW192", LocalDateTime.of(2025,8,21,7,12), LocalDateTime.of(2025,8,21,12,20)));
        database.put(3L, new Car(3L, "ERZ777", LocalDateTime.of(2025,8,21,8,0), null));

    }

    @Override
    public Car getById(Long id) {
        return database.getOrDefault(id,null);
    }
}
