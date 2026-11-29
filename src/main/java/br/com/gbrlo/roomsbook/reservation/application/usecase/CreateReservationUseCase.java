package br.com.gbrlo.roomsbook.reservation.application.usecase;

import br.com.gbrlo.roomsbook.reservation.application.model.ReservationNew;
import br.com.gbrlo.roomsbook.reservation.application.model.ReservationSummary;
import br.com.gbrlo.roomsbook.reservation.domain.exception.ReservationBusinessException;
import br.com.gbrlo.roomsbook.reservation.domain.repository.ReservationRepository;
import br.com.gbrlo.roomsbook.room.domain.repository.RoomRepository;
import br.com.gbrlo.roomsbook.user.domain.repository.UserRepository;

public class CreateReservationUseCase {

    private final ReservationRepository reservationRepository;
    private final RoomRepository roomRepository;
    private final UserRepository userRepository;

    public CreateReservationUseCase(ReservationRepository reservationRepository, RoomRepository roomRepository, UserRepository userRepository) {
        this.reservationRepository = reservationRepository;
        this.roomRepository = roomRepository;
        this.userRepository = userRepository;
    }

    public ReservationSummary execute(ReservationNew reservationNew) {
        userRepository.findBy(reservationNew.userId())
                .orElseThrow(() -> new ReservationBusinessException("User not found."));

        roomRepository.findById(reservationNew.roomId())
                .orElseThrow(() -> new ReservationBusinessException("Room not found."));

        boolean hasConflict = reservationRepository
                .existsOverlappingReservation(reservationNew.roomId(),
                        reservationNew.interval().checkIn(),
                        reservationNew.interval().checkOut());

        if (hasConflict) {
            throw new ReservationBusinessException("Room already has a reservation for the requested time slot.");
        }

        var created = reservationRepository.save(reservationNew.toReservation());
        return ReservationSummary.from(created);
    }
}
