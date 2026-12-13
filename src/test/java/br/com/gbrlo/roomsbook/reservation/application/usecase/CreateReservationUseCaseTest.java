package br.com.gbrlo.roomsbook.reservation.application.usecase;

import br.com.gbrlo.roomsbook.config.TestcontainersConfig;
import br.com.gbrlo.roomsbook.reservation.application.model.CheckInterval;
import br.com.gbrlo.roomsbook.reservation.application.model.ReservationNew;
import br.com.gbrlo.roomsbook.reservation.domain.exception.ReservationBusinessException;
import br.com.gbrlo.roomsbook.reservation.domain.repository.ReservationRepository;
import br.com.gbrlo.roomsbook.reservation.infrastructure.persistence.ReservationRepositoryAdapter;
import br.com.gbrlo.roomsbook.reservation.util.ReservationConstructor;
import br.com.gbrlo.roomsbook.room.domain.model.Room;
import br.com.gbrlo.roomsbook.room.domain.repository.RoomRepository;
import br.com.gbrlo.roomsbook.room.infrastructure.persistence.RoomRepositoryAdapter;
import br.com.gbrlo.roomsbook.user.domain.model.User;
import br.com.gbrlo.roomsbook.user.domain.repository.UserRepository;
import br.com.gbrlo.roomsbook.user.infrastructure.persistence.UserRepositoryAdapter;
import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.context.annotation.Import;

import java.time.LocalDateTime;

import static org.assertj.core.api.Assertions.assertThatThrownBy;
import static org.junit.jupiter.api.Assertions.assertNotNull;

@SpringBootTest
@Import({
        TestcontainersConfig.class,
        RoomRepositoryAdapter.class,
        UserRepositoryAdapter.class,
        ReservationRepositoryAdapter.class
})
class CreateReservationUseCaseTest {

    @Autowired
    private CreateReservationUseCase createReservationUseCase;

    private static Long roomId;
    private static Long userId;

    @BeforeAll
    static void setUp(
            @Autowired RoomRepository roomRepository,
            @Autowired UserRepository userRepository,
            @Autowired ReservationRepository reservationRepository
    ) {
        roomId = roomRepository.save(new Room(null, "Party room", 200, 500)).getId();
        userId = userRepository.save(new User(null, "Bob Black", "bob@email.com", "bob123")).getId();

        var res1 = ReservationConstructor.createActive(roomId, userId, LocalDateTime.of(2026, 1, 10, 7, 0), 60L);
        var res2 = ReservationConstructor.createActive(roomId, userId, LocalDateTime.of(2026, 1, 11, 8, 0), 120L);
        var res3 = ReservationConstructor.createActive(roomId, userId, LocalDateTime.of(2026, 1, 12, 9, 0), 180L);

        reservationRepository.save(res1);
        reservationRepository.save(res2);
        reservationRepository.save(res3);
    }

    @Test
    void shouldCreateReservation() {
        var reservationNew = new ReservationNew(roomId, userId, new CheckInterval(LocalDateTime.of(2026, 1, 13, 7, 0), 60L));
        var reservationSummary = createReservationUseCase.execute(reservationNew);

        assertNotNull(reservationSummary);
        assertNotNull(reservationSummary.id());
    }

    @Test
    void shouldCreateReservationExtremeCheckOutLimit() {
        var reservationNew = new ReservationNew(roomId, userId, new CheckInterval(LocalDateTime.of(2026, 1, 12, 8, 0), 60L));
        var reservationSummary = createReservationUseCase.execute(reservationNew);

        assertNotNull(reservationSummary);
        assertNotNull(reservationSummary.id());
    }

    @Test
    void shouldCreateReservationExtremeCheckInLimit() {
        var reservationNew = new ReservationNew(roomId, userId, new CheckInterval(LocalDateTime.of(2026, 1, 12, 12, 0), 60L));
        var reservationSummary = createReservationUseCase.execute(reservationNew);

        assertNotNull(reservationSummary);
        assertNotNull(reservationSummary.id());
    }

    @Test
    void shouldThrowWhenUserDoesNotExist() {
        var reservationNew = new ReservationNew(roomId, 99L, new CheckInterval(LocalDateTime.of(2026, 1, 10, 8, 0), 60L));

        assertThatThrownBy(() -> createReservationUseCase.execute(reservationNew))
                .isInstanceOf(ReservationBusinessException.class)
                .message().isEqualTo("User not found.");
    }

    @Test
    void shouldThrowWhenRoomDoesNotExist() {
        var reservationNew = new ReservationNew(99L, userId, new CheckInterval(LocalDateTime.of(2026, 1, 10, 8, 0), 60L));

        assertThatThrownBy(() -> createReservationUseCase.execute(reservationNew))
                .isInstanceOf(ReservationBusinessException.class)
                .message().isEqualTo("Room not found.");
    }

    @Test
    void shouldThrowWhenRoomAlreadyReserved() {
        var reservationNew = new ReservationNew(roomId, userId, new CheckInterval(LocalDateTime.of(2026, 1, 10, 7, 0), 120L));

        assertThatThrownBy(() -> createReservationUseCase.execute(reservationNew))
                .isInstanceOf(ReservationBusinessException.class)
                .message().isEqualTo("Room already has a reservation for the requested time slot.");
    }
}