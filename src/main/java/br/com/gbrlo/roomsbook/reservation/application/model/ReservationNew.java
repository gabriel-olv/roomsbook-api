package br.com.gbrlo.roomsbook.reservation.application.model;

import br.com.gbrlo.roomsbook.reservation.domain.model.Reservation;

import java.time.LocalDateTime;

public record ReservationNew(Long roomId, Long userId, LocalDateTime checkIn, Integer durationInMinutes) {
    public Reservation toReservation() {
        var checkOut = checkIn.plusMinutes(durationInMinutes);
        return new Reservation(null, roomId, userId, LocalDateTime.now(), checkIn, checkOut);
    }
}
