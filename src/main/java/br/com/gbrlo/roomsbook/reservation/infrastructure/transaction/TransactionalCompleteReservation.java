package br.com.gbrlo.roomsbook.reservation.infrastructure.transaction;

import br.com.gbrlo.roomsbook.reservation.application.usecase.CompleteReservationUseCase;
import br.com.gbrlo.roomsbook.reservation.domain.repository.ReservationRepository;
import org.springframework.stereotype.Component;
import org.springframework.transaction.annotation.Transactional;

@Component
public class TransactionalCompleteReservation extends CompleteReservationUseCase {

    public TransactionalCompleteReservation(ReservationRepository reservationRepository) {
        super(reservationRepository);
    }

    @Override
    @Transactional
    public void execute(Long reservationId) {
        super.execute(reservationId);
    }
}
