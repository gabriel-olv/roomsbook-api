package br.com.gbrlo.roomsbook.reservation.application.usecase;

import br.com.gbrlo.roomsbook.reservation.application.model.ReservationSummary;

public interface GetReservationByIdUseCase {
    ReservationSummary execute(Long reservationId);
}
