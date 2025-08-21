package app.service;

import app.model.Ticket;
import app.model.Payment;
import app.repository.TicketRepository;
import org.springframework.stereotype.Service;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import app.util.TimeCalculator;
import app.util.PriceCalculator;

@Service
public class TicketServiceImpl implements TicketService {

    private final TicketRepository repository;

    public TicketServiceImpl(TicketRepository repository) {
        this.repository = repository;
    }

    @Override
    public Ticket getById(Long id) {
        return repository.getById(id);
    }

    /**
     * Закрытие билета: фиксируем выезд, считаем время парковки и стоимость.
     */
    public Ticket closeTicket(Long ticketId) {
        Ticket ticket = repository.getById(ticketId);
        if (ticket == null) {
            throw new IllegalArgumentException("Билет с таким ID не найден");
        }

        // 1. Устанавливаем exitDateTime на текущее время
        ticket.getCar().setExitDateTime(LocalDateTime.now());

        // 2. Вычисляем длительность парковки в часах
        double hours = TimeCalculator.calculateHours(
                ticket.getCar().getEntryDateTime(),
                ticket.getCar().getExitDateTime()
        );

        // 3. Вычисляем стоимость
        double price = PriceCalculator.calculatePrice(hours, ticket.getParkingSpot().getPricePerHour());

        // 4. Создаём объект Payment и связываем с билетом
        Payment payment = new Payment(1L,new BigDecimal(5),LocalDateTime.of(2025,8,21,5,23), Payment.PaymentStatus.COMPLETED,ticket.getPayment().getTicket());
        payment.setAmount(BigDecimal.valueOf(price));
        payment.setPaymentTime(LocalDateTime.now());
        ticket.setPayment(payment);

        // Обновляем статус билета
        ticket.setStatus(Ticket.TicketStatus.Paid);

        // Сохраняем изменения в репозитории
        repository.save(ticket);

        return ticket;
    }
}
