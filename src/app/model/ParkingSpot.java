package app.model;

import java.util.Objects;

public class ParkingSpot {
    public double getPricePerHour() {
        return pricePerHour;
    }

    public enum ParkingStatus {FREE, OCCUPIED, RESERVED};
    private Long id;
    private Integer spotNumber;
    private Integer level;
    private ParkingStatus status;
    private Car car;
    private double pricePerHour;

    public ParkingSpot(Long id, Integer spotNumber, Integer level, ParkingStatus status, Car car, double pricePerHour) {
        this.id = id;
        this.spotNumber = spotNumber;
        this.level = level;
        this.status = status;
        this.car = car;
        this.pricePerHour = pricePerHour;
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public Integer getSpotNumber() {
        return spotNumber;
    }

    public void setSpotNumber(Integer spotNumber) {
        this.spotNumber = spotNumber;
    }

    public Integer getLevel() {
        return level;
    }

    public void setLevel(Integer level) {
        this.level = level;
    }

    public Car getCar() {
        return car;
    }

    public void setCar(Car car) {
        this.car = car;
    }


    @Override
    public String toString() {
        return "ParkingSpot{" +
                "id=" + id +
                ", spotNumber=" + spotNumber +
                ", level=" + level +
                ", car=" + car +
                '}';
    }

    @Override
    public boolean equals(Object object) {
        if (!(object instanceof ParkingSpot that)) return false;
        return Objects.equals(id, that.id) && Objects.equals(spotNumber, that.spotNumber) && Objects.equals(level, that.level) && Objects.equals(car, that.car);
    }

    @Override
    public int hashCode() {
        return Objects.hash(id, spotNumber, level, car);
    }
}
