package br.com.gbrlo.roomsbook.reservation.application.model;

import java.time.LocalDateTime;

public record CheckInterval(LocalDateTime checkIn, Long durationInMinutes) {

    public LocalDateTime checkOut() {
        return checkIn.plusMinutes(durationInMinutes);
    }
}
