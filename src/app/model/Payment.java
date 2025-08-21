package app.model;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.Objects;

public class Payment {
    public enum PaymentStatus {PENDING, COMPLETED, FAILED} ;
    private Long id;
    private BigDecimal amount;
    private LocalDateTime paymentTime;
    private PaymentStatus status;
    private Ticket ticket;

    public Payment(Long id, BigDecimal amount, LocalDateTime paymentTime, PaymentStatus completed, Ticket ticket) {
        this.id = id;
        this.amount = amount;
        this.paymentTime = paymentTime;
        this.ticket = ticket;
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public BigDecimal getAmount() {
        return amount;
    }

    public void setAmount(BigDecimal amount) {
        this.amount = amount;
    }

    public LocalDateTime getPaymentTime() {
        return paymentTime;
    }

    public void setPaymentTime(LocalDateTime paymentTime) {
        this.paymentTime = paymentTime;
    }

    public Ticket getTicket() {
        return ticket;
    }

    public void setTicket(Ticket ticket) {
        this.ticket = ticket;
    }

    @Override
    public String toString() {
        return "Payment{" +
                "id=" + id +
                ", amount=" + amount +
                ", paymentTime=" + paymentTime +
                ", ticket=" + ticket +
                '}';
    }

    @Override
    public boolean equals(Object object) {
        if (!(object instanceof Payment payment)) return false;
        return Objects.equals(id, payment.id) && Objects.equals(amount, payment.amount) && Objects.equals(paymentTime, payment.paymentTime) && Objects.equals(ticket, payment.ticket);
    }

    @Override
    public int hashCode() {
        return Objects.hash(id, amount, paymentTime, ticket);
    }
}


