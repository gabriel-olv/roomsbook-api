package br.com.gbrlo.roomsbook.reservation.application.usecase;

import br.com.gbrlo.roomsbook.reservation.application.model.ReservationSummary;
import br.com.gbrlo.roomsbook.reservation.domain.exception.ReservationNotFoundException;
import br.com.gbrlo.roomsbook.reservation.domain.repository.ReservationRepository;

public class GetReservationByIdUseCase {

    private final ReservationRepository reservationRepository;

    public GetReservationByIdUseCase(ReservationRepository reservationRepository) {
        this.reservationRepository = reservationRepository;
    }

    public ReservationSummary execute(Long reservationId) {
        var reservation = reservationRepository.findById(reservationId)
                .orElseThrow(() -> new ReservationNotFoundException(reservationId));
        return ReservationSummary.from(reservation);
    }
}
