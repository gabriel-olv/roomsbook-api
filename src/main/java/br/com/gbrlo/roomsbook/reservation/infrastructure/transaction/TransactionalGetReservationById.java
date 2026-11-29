package br.com.gbrlo.roomsbook.reservation.infrastructure.transaction;

import br.com.gbrlo.roomsbook.reservation.application.model.ReservationSummary;
import br.com.gbrlo.roomsbook.reservation.application.usecase.GetReservationByIdUseCase;
import br.com.gbrlo.roomsbook.reservation.domain.repository.ReservationRepository;
import org.springframework.stereotype.Component;
import org.springframework.transaction.annotation.Transactional;

@Component
public class TransactionalGetReservationById extends GetReservationByIdUseCase {

    public TransactionalGetReservationById(ReservationRepository reservationRepository) {
        super(reservationRepository);
    }

    @Override
    @Transactional(readOnly = true)
    public ReservationSummary execute(Long reservationId) {
        return super.execute(reservationId);
    }
}
