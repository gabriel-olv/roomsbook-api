package br.com.gbrlo.roomsbook.reservation.application.usecase;

import br.com.gbrlo.roomsbook.config.TestcontainersConfig;
import br.com.gbrlo.roomsbook.reservation.domain.exception.ReservationBusinessException;
import br.com.gbrlo.roomsbook.reservation.domain.model.ReservationStatus;
import br.com.gbrlo.roomsbook.reservation.domain.repository.ReservationRepository;
import br.com.gbrlo.roomsbook.reservation.infrastructure.persistence.ReservationRepositoryAdapter;
import br.com.gbrlo.roomsbook.reservation.util.ReservationConstructor;
import br.com.gbrlo.roomsbook.room.domain.model.Room;
import br.com.gbrlo.roomsbook.room.domain.repository.RoomRepository;
import br.com.gbrlo.roomsbook.user.domain.model.User;
import br.com.gbrlo.roomsbook.user.domain.repository.UserRepository;
import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.context.annotation.Import;

import java.time.LocalDateTime;

import static org.assertj.core.api.Assertions.assertThatThrownBy;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotNull;

@SpringBootTest
@Import({TestcontainersConfig.class, ReservationRepositoryAdapter.class})
class CancelReservationUseCaseTest {

    @Autowired
    private CancelReservationUseCase cancelReservationUseCase;

    @Autowired
    private ReservationRepository reservationRepository;

    private static Long roomId;
    private static Long userId;
    private static Long reservationId;

    @BeforeAll
    static void setUp(
            @Autowired RoomRepository roomRepository,
            @Autowired UserRepository userRepository,
            @Autowired ReservationRepository reservationRepository
    ) {
        roomId = roomRepository.save(new Room(null, "Party room", 200, 500)).getId();
        userId = userRepository.save(new User(null, "Bob Black", "bob@email.com", "bob123")).getId();
    }

    @BeforeEach
    void setUpEach() {
        var res = ReservationConstructor.createActive(roomId, userId, LocalDateTime.of(2026, 1, 10, 7, 0), 60L);
        reservationId = reservationRepository.save(res).getId();
    }

    @Test
    void shouldCancelReservation() {
        cancelReservationUseCase.execute(reservationId);

        var retrieved = reservationRepository.findById(reservationId).orElse(null);

        assertNotNull(retrieved);
        assertEquals(ReservationStatus.CANCELLED, retrieved.getStatus());
    }

    @Test
    void shouldThrowWhenIsNotActive() {
        cancelReservationUseCase.execute(reservationId);

        assertThatThrownBy(() -> cancelReservationUseCase.execute(reservationId))
                .isInstanceOf(ReservationBusinessException.class)
                .message().isEqualTo("Cannot cancel a reservation when it is not active.");
    }
}