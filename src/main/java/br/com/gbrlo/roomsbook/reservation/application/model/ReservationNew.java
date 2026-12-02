package br.com.gbrlo.roomsbook.reservation.application.model;

import br.com.gbrlo.roomsbook.reservation.domain.model.Reservation;
import br.com.gbrlo.roomsbook.reservation.domain.model.ReservationStatus;
import jakarta.validation.Valid;
import jakarta.validation.constraints.NotNull;

import java.time.LocalDateTime;

public record ReservationNew(
        @NotNull(message = "Room id is required")
        Long roomId,

        @NotNull(message = "User id is required")
        Long userId,

        @NotNull(message = "Check interval is required")
        @Valid
        CheckInterval interval) {

    public Reservation toReservation() {
        return new Reservation(null, roomId, userId, LocalDateTime.now(), interval.checkIn(), interval.checkOut(), ReservationStatus.ACTIVE);
    }
}
