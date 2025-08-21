package app.model;

import java.time.LocalDateTime;
import java.util.Objects;

public class Ticket {
    public void setStatus(TicketStatus ticketStatus) {
    }

    public enum TicketStatus { Active, Paid, Expired };
    private Long id;
    private LocalDateTime issueTime;
    private TicketStatus status;
    private Car car;
    private ParkingSpot parkingSpot;
    private Payment payment;

    public Ticket(Long id, LocalDateTime issueTime, TicketStatus status, Car car, ParkingSpot parkingSpot, Payment payment) {
        this.id = id;
        this.issueTime = issueTime;
        this.car = car;
        this.parkingSpot = parkingSpot;
        this.payment = payment;
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public LocalDateTime getIssueTime() {
        return issueTime;
    }

    public void setIssueTime(LocalDateTime issueTime) {
        this.issueTime = issueTime;
    }

    public Car getCar() {
        return car;
    }

    public void setCar(Car car) {
        this.car = car;
    }

    public ParkingSpot getParkingSpot() {
        return parkingSpot;
    }

    public void setParkingSpot(ParkingSpot parkingSpot) {
        this.parkingSpot = parkingSpot;
    }

    public Payment getPayment() {
        return payment;
    }

    public void setPayment(Payment payment) {
        this.payment = payment;
    }

    @Override
    public String toString() {
        return "Ticket{" +
                "id=" + id +
                ", issueTime=" + issueTime +
                ", car=" + car +
                ", parkingSpot=" + parkingSpot +
                ", payment=" + payment +
                '}';
    }

    @Override
    public boolean equals(Object object) {
        if (!(object instanceof Ticket ticket)) return false;
        return Objects.equals(id, ticket.id) && Objects.equals(issueTime, ticket.issueTime) && Objects.equals(car, ticket.car) && Objects.equals(parkingSpot, ticket.parkingSpot) && Objects.equals(payment, ticket.payment);
    }

    @Override
    public int hashCode() {
        return Objects.hash(id, issueTime, car, parkingSpot, payment);
    }
}
