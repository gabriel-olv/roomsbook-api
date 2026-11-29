package br.com.gbrlo.roomsbook.reservation.infrastructure.transaction;

import br.com.gbrlo.roomsbook.reservation.application.model.ReservationNew;
import br.com.gbrlo.roomsbook.reservation.application.model.ReservationSummary;
import br.com.gbrlo.roomsbook.reservation.application.usecase.CreateReservationUseCase;
import br.com.gbrlo.roomsbook.reservation.domain.repository.ReservationRepository;
import br.com.gbrlo.roomsbook.room.domain.repository.RoomRepository;
import br.com.gbrlo.roomsbook.user.domain.repository.UserRepository;
import org.springframework.stereotype.Component;
import org.springframework.transaction.annotation.Transactional;

@Component
public class TransactionalCreateReservation extends CreateReservationUseCase {

    public TransactionalCreateReservation(ReservationRepository reservationRepository,
                                          RoomRepository roomRepository,
                                          UserRepository userRepository) {
        super(reservationRepository, roomRepository, userRepository);
    }

    @Override
    @Transactional
    public ReservationSummary execute(ReservationNew reservationNew) {
        return super.execute(reservationNew);
    }
}
