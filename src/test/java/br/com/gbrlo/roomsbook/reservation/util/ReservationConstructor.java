package br.com.gbrlo.roomsbook.reservation.util;

import br.com.gbrlo.roomsbook.reservation.domain.model.Reservation;
import br.com.gbrlo.roomsbook.reservation.domain.model.ReservationStatus;

import java.time.LocalDateTime;

public class ReservationConstructor {

    public static Reservation createActive(Long roomId,
                                           Long userId,
                                           LocalDateTime checkIn,
                                           Long durationInMinutes) {
        return new Reservation(null,
                roomId,
                userId,
                LocalDateTime.now(),
                checkIn,
                checkIn.plusMinutes(durationInMinutes),
                ReservationStatus.ACTIVE);
    }
}
