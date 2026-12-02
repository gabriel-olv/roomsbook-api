package br.com.gbrlo.roomsbook.reservation.application.model;

import jakarta.validation.constraints.FutureOrPresent;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotNull;

import java.time.LocalDateTime;

public record CheckInterval(
        @NotNull(message = "Check-in is required")
        @FutureOrPresent(message = "Check-in date and time must not be in the past.")
        LocalDateTime checkIn,

        @NotNull(message = "Duration in minutes is required")
        @Min(value = 10, message = "Duration in minutes must be greater than or equal to {value}")
        Long minutes) {

    public LocalDateTime checkOut() {
        return checkIn.plusMinutes(minutes);
    }
}
