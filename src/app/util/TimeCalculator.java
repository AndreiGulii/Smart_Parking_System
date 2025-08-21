package app.util;

import java.time.Duration;
import java.time.LocalDateTime;

public class TimeCalculator {

    public static double calculateHours(LocalDateTime entryDateTime, LocalDateTime exitDateTime) {
        if (entryDateTime == null) {
            throw new IllegalArgumentException("entryDateTime не может быть null");
        }

        LocalDateTime endTime = (exitDateTime != null) ? exitDateTime : LocalDateTime.now();

        Duration duration = Duration.between(entryDateTime, endTime);
        double hours = duration.toMinutes() / 60.0;

        // Округляем до 2 знаков после запятой
        return Math.round(hours * 100.0) / 100.0;
    }
}

