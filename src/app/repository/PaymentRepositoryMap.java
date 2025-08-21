package app.repository;

import app.model.Payment;
import app.model.Ticket;
import org.springframework.stereotype.Repository;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.HashMap;
import java.util.Map;

@Repository
public class PaymentRepositoryMap implements PaymentRepository {

    private final Map<Long, Payment> database = new HashMap<>();
    private final TicketRepository ticketRepository;


    public PaymentRepositoryMap(TicketRepository ticketRepository) {
        this.ticketRepository = ticketRepository;
        initData();
    }

    private void initData() {
        // Берём билеты по ID из TicketRepository
        Ticket ticket1 = ticketRepository.getById(1L);
        Ticket ticket2 = ticketRepository.getById(2L);
        Ticket ticket3 = ticketRepository.getById(3L);

        // Создаём оплаты с ссылкой на Ticket
        database.put(1L, new Payment(
                1L,
                new BigDecimal("12.50"),
                LocalDateTime.of(2025, 8, 21, 18, 30),
                Payment.PaymentStatus.COMPLETED,
                ticket1
        ));

        database.put(2L, new Payment(
                2L,
                new BigDecimal("7.00"),
                LocalDateTime.of(2025, 8, 21, 12, 15),
                Payment.PaymentStatus.PENDING,
                ticket2
        ));

        database.put(3L, new Payment(
                3L,
                new BigDecimal("20.00"),
                LocalDateTime.of(2025, 8, 20, 20, 45),
                Payment.PaymentStatus.FAILED,
                ticket3
        ));
    }

    @Override
    public Payment getById(Long id) {
        return database.getOrDefault(id, null);
    }

    @Override
    public void save(Payment payment) {
        database.put(payment.getId(), payment);
    }
}