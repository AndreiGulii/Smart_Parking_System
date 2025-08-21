package app.repository;

import app.model.Car;
import app.model.ParkingSpot;
import app.model.Payment;
import app.model.Ticket;
import org.springframework.stereotype.Repository;

import java.time.LocalDateTime;
import java.util.HashMap;
import java.util.Map;

@Repository
public class TicketRepositoryMap implements TicketRepository {

    private final Map<Long, Ticket> database = new HashMap<>();

    private final CarRepository carRepository;
    private final ParkingSpotRepository parkingSpotRepository;

    public TicketRepositoryMap(CarRepository carRepository,
                               ParkingSpotRepository parkingSpotRepository) {
        this.carRepository = carRepository;
        this.parkingSpotRepository = parkingSpotRepository;
        initData();
    }

    private void initData() {
        // Берём машины из CarRepositoryMap
        Car car1 = carRepository.getById(1L);
        Car car2 = carRepository.getById(2L);


        // Берём парковочные места из ParkingSpotRepositoryMap
        ParkingSpot spot1 = parkingSpotRepository.getById(1001L);
        ParkingSpot spot2 = parkingSpotRepository.getById(1002L);

        // Создаём билеты
        Ticket ticket1 = new Ticket(
                1L,
                LocalDateTime.of(2025, 8, 21, 12, 33),
                Ticket.TicketStatus.Active,
                car1,
                spot1,
                 null
                 // пока без оплаты
        );

        Ticket ticket2 = new Ticket(
                2L,
                LocalDateTime.of(2025, 8, 21, 7, 12),
                Ticket.TicketStatus.Paid,
                car2,
                spot2,
                null
                 // можно добавить Payment позже
        );
        database.put(ticket1.getId(), ticket1);
        database.put(ticket2.getId(), ticket2);
    }

    @Override
    public Ticket getById(Long id) {
        return database.getOrDefault(id, null);
    }

    @Override
    public void save(Ticket ticket) {
        database.put(ticket.getId(), ticket);
    }
}
