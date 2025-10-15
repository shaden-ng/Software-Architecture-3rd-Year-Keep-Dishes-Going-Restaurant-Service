package be.kdg.sa.restaurantservice.domain.restaurant;

import jakarta.persistence.*;
import java.time.DayOfWeek;
import java.time.LocalTime;

public class OpeningHour {
    private DayOfWeek day;

    private LocalTime open;
    private LocalTime close;

    public OpeningHour() {}

    public OpeningHour(DayOfWeek day, LocalTime open, LocalTime close) {
        this.day = day;
        this.open = open;
        this.close = close;
    }

    public DayOfWeek getDay() { return day; }
    public LocalTime getOpen() { return open; }
    public LocalTime getClose() { return close; }
}
