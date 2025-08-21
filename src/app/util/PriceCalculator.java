package app.util;

public class PriceCalculator {

    public static double calculatePrice(double hours, double pricePerHour) {
        if (hours < 0) {
            throw new IllegalArgumentException("Время парковки не может быть отрицательным");
        }
        if (pricePerHour < 0) {
            throw new IllegalArgumentException("Цена за час не может быть отрицательной");
        }
        double price = hours * pricePerHour;
        return Math.round(price * 100.0) / 100.0;
    }
}