package be.kdg.sa.restaurantservice.infrastructure.restaurant.jpa;

import jakarta.persistence.*;
import java.time.DayOfWeek;
import java.time.LocalTime;

@Embeddable
public class JpaOpeningHour {
    @Enumerated(EnumType.STRING)
    private DayOfWeek day;
    private LocalTime open;
    private LocalTime close;

    protected JpaOpeningHour() {}

    public JpaOpeningHour(DayOfWeek day, LocalTime open, LocalTime close) {
        this.day = day;
        this.open = open;
        this.close = close;
    }

    public DayOfWeek getDay() { return day; }
    public LocalTime getOpen() { return open; }
    public LocalTime getClose() { return close; }

    public static JpaOpeningHour fromDomain(be.kdg.sa.restaurantservice.domain.restaurant.OpeningHour domain) {
        return new JpaOpeningHour(domain.getDay(), domain.getOpen(), domain.getClose());
    }

    public be.kdg.sa.restaurantservice.domain.restaurant.OpeningHour toDomain() {
        return new be.kdg.sa.restaurantservice.domain.restaurant.OpeningHour(day, open, close);
    }
}
