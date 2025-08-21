package app.model;

import java.time.LocalDateTime;
import java.util.Objects;

public class Car {
    private Long id;
    private String carRegistrationNumber;
    private LocalDateTime entryDateTime;
    private LocalDateTime exitDateTime;

    public Car(Long id, String carRegistrationNumber, LocalDateTime entryDateTime, LocalDateTime exitDateTime) {
        this.id = id;
        this.carRegistrationNumber = carRegistrationNumber;
        this.entryDateTime = entryDateTime;
        this.exitDateTime = exitDateTime;
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getCarRegistrationNumber() {
        return carRegistrationNumber;
    }

    public void setCarRegistrationNumber(String carRegistrationNumber) {
        this.carRegistrationNumber = carRegistrationNumber;
    }

    public LocalDateTime getEntryDateTime() {
        return entryDateTime;
    }

    public void setEntryDateTime(LocalDateTime entryDateTime) {
        this.entryDateTime = entryDateTime;
    }

    public LocalDateTime getExitDateTime() {
        return exitDateTime;
    }

    public void setExitDateTime(LocalDateTime exitDateTime) {
        this.exitDateTime = exitDateTime;
    }

    @Override
    public String toString() {
        return "Car{" +
                "id=" + id +
                ", carRegistrationNumber='" + carRegistrationNumber + '\'' +
                ", entryDateTime=" + entryDateTime +
                ", exitDateTime=" + exitDateTime +
                '}';
    }

    @Override
    public boolean equals(Object object) {
        if (!(object instanceof Car car)) return false;
        return Objects.equals(id, car.id) && Objects.equals(carRegistrationNumber, car.carRegistrationNumber) && Objects.equals(entryDateTime, car.entryDateTime) && Objects.equals(exitDateTime, car.exitDateTime);
    }

    @Override
    public int hashCode() {
        return Objects.hash(id, carRegistrationNumber, entryDateTime, exitDateTime);
    }
}
