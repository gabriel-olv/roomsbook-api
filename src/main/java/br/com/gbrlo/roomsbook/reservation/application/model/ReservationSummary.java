package br.com.gbrlo.roomsbook.reservation.application.model;

import br.com.gbrlo.roomsbook.reservation.domain.model.Reservation;

import java.time.LocalDateTime;

public record ReservationSummary(
        Long id,
        Long roomId,
        Long userId,
        LocalDateTime createdAt,
        LocalDateTime checkIn,
        LocalDateTime checkOut,
        String status) {

    public static ReservationSummary from(Reservation reservation) {
        return new ReservationSummary(
                reservation.getId(),
                reservation.getRoomId(),
                reservation.getUserId(),
                reservation.getCreatedAt(),
                reservation.getCheckIn(),
                reservation.getCheckOut(),
                reservation.getStatus().getDescription());
    }
}
