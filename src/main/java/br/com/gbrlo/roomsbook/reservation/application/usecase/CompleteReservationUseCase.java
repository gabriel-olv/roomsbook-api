package br.com.gbrlo.roomsbook.reservation.application.usecase;

import br.com.gbrlo.roomsbook.reservation.domain.exception.ReservationNotFoundException;
import br.com.gbrlo.roomsbook.reservation.domain.repository.ReservationRepository;

public class CompleteReservationUseCase {

    private final ReservationRepository reservationRepository;

    public CompleteReservationUseCase(ReservationRepository reservationRepository) {
        this.reservationRepository = reservationRepository;
    }

    public void execute(Long reservationId) {
        var reservation = reservationRepository.findById(reservationId)
                .orElseThrow(() -> new ReservationNotFoundException(reservationId));

        reservation.complete();
        reservationRepository.save(reservation);
    }
}
