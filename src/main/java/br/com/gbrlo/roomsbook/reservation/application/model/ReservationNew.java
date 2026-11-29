package br.com.gbrlo.roomsbook.reservation.application.model;

import br.com.gbrlo.roomsbook.reservation.domain.model.Reservation;
import br.com.gbrlo.roomsbook.reservation.domain.model.ReservationStatus;

import java.time.LocalDateTime;

public record ReservationNew(Long roomId, Long userId, CheckInterval interval) {
    public Reservation toReservation() {
        return new Reservation(null, roomId, userId, LocalDateTime.now(), interval.checkIn(), interval.checkOut(), ReservationStatus.ACTIVE);
    }
}
