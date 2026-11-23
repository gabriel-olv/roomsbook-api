package br.com.gbrlo.roomsbook.reservation.application.usecase;

import br.com.gbrlo.roomsbook.reservation.application.model.ReservationNew;
import br.com.gbrlo.roomsbook.reservation.application.model.ReservationSummary;

public interface CreateReservationUseCase {
    ReservationSummary execute(ReservationNew reservationNew);
}
