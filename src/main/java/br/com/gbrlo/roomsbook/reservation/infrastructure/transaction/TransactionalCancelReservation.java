package br.com.gbrlo.roomsbook.reservation.infrastructure.transaction;

import br.com.gbrlo.roomsbook.reservation.application.usecase.CancelReservationUseCase;
import br.com.gbrlo.roomsbook.reservation.domain.repository.ReservationRepository;
import org.springframework.stereotype.Component;
import org.springframework.transaction.annotation.Transactional;

@Component
public class TransactionalCancelReservation extends CancelReservationUseCase {

    public TransactionalCancelReservation(ReservationRepository reservationRepository) {
        super(reservationRepository);
    }

    @Override
    @Transactional
    public void execute(Long reservationId) {
        super.execute(reservationId);
    }
}
