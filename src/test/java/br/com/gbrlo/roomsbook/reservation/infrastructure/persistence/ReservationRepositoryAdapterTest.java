package br.com.gbrlo.roomsbook.reservation.infrastructure.persistence;

import br.com.gbrlo.roomsbook.common.domain.pagination.PageParam;
import br.com.gbrlo.roomsbook.common.domain.pagination.PageParamOrder;
import br.com.gbrlo.roomsbook.config.TestcontainersConfig;
import br.com.gbrlo.roomsbook.reservation.domain.model.Reservation;
import br.com.gbrlo.roomsbook.reservation.domain.repository.ReservationRepository;
import br.com.gbrlo.roomsbook.room.domain.model.Room;
import br.com.gbrlo.roomsbook.room.domain.repository.RoomRepository;
import br.com.gbrlo.roomsbook.room.infrastructure.persistence.RoomRepositoryAdapter;
import br.com.gbrlo.roomsbook.user.domain.model.User;
import br.com.gbrlo.roomsbook.user.domain.repository.UserRepository;
import br.com.gbrlo.roomsbook.user.infrastructure.persistence.UserRepositoryAdapter;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.data.jpa.test.autoconfigure.DataJpaTest;
import org.springframework.boot.jdbc.test.autoconfigure.AutoConfigureTestDatabase;
import org.springframework.context.annotation.Import;

import java.time.LocalDateTime;

import static org.assertj.core.api.Assertions.assertThat;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotNull;

@DataJpaTest
@Import({
        TestcontainersConfig.class,
        ReservationRepositoryAdapter.class,
        RoomRepositoryAdapter.class,
        UserRepositoryAdapter.class
})
@AutoConfigureTestDatabase(
        replace = AutoConfigureTestDatabase.Replace.NONE
)
class ReservationRepositoryAdapterTest {

    @Autowired
    private ReservationRepository reservationRepository;

    @Autowired
    private RoomRepository roomRepository;

    @Autowired
    private UserRepository userRepository;

    private User user;

    private Room room;

    @BeforeEach
    void setUp() {
        user = new User(null, "Oliver Green");
        user = userRepository.save(user);

        room = new Room(null, "Meeting room", 102, 10);
        room = roomRepository.save(room);
    }

    @Test
    void shouldSaveAReservation() {
        var userId = user.getId();
        var roomId = room.getId();
        var createdAt = LocalDateTime.now();
        var checkIn = LocalDateTime.of(2026, 11, 10, 10, 0);
        var checkOut = LocalDateTime.of(2026, 11, 10, 12, 0);
        var reservation = new Reservation(null, roomId, userId, createdAt, checkIn, checkOut);

        var persisted = reservationRepository.save(reservation);

        assertNotNull(persisted);
        assertNotNull(persisted.getId());
    }

    @Test
    void shouldFindAReservation() {
        var userId = user.getId();
        var roomId = room.getId();
        var createdAt = LocalDateTime.now();
        var checkIn = LocalDateTime.of(2026, 11, 10, 10, 0);
        var checkOut = LocalDateTime.of(2026, 11, 10, 12, 0);
        var reservation = new Reservation(null, roomId, userId, createdAt, checkIn, checkOut);
        var persisted = reservationRepository.save(reservation);
        var reservationId = persisted.getId();

        var found = reservationRepository.findById(reservationId).orElse(null);

        assertNotNull(found);
        assertEquals(LocalDateTime.of(2026, 11, 10, 10, 0), found.getCheckIn());
    }

    @Test
    void shouldFindAllPaginated() {
        var userId = user.getId();
        var roomId = room.getId();
        var createdAt = LocalDateTime.now();
        var checkIn1 = LocalDateTime.of(2026, 11, 10, 10, 0);
        var checkOut1 = LocalDateTime.of(2026, 11, 10, 12, 0);
        var checkIn2 = LocalDateTime.of(2026, 11, 10, 13, 0);
        var checkOut2 = LocalDateTime.of(2026, 11, 10, 15, 0);
        var checkIn3 = LocalDateTime.of(2026, 11, 10, 15, 0);
        var checkOut3 = LocalDateTime.of(2026, 11, 10, 17, 0);
        var reservation1 = new Reservation(null, roomId, userId, createdAt, checkIn1, checkOut1);
        var reservation2 = new Reservation(null, roomId, userId, createdAt, checkIn2, checkOut2);
        var reservation3 = new Reservation(null, roomId, userId, createdAt, checkIn3, checkOut3);
        reservationRepository.save(reservation1);
        reservationRepository.save(reservation2);
        reservationRepository.save(reservation3);

        var foundPage = reservationRepository.findAll(new PageParam(0, 1, PageParamOrder.descendingByField("checkIn")));

        assertNotNull(foundPage);
        assertEquals(3, foundPage.totalElements());
        assertEquals(3, foundPage.totalPages());
        assertThat(foundPage.content())
                .extracting(Reservation::getCheckOut)
                .containsExactly(LocalDateTime.of(2026, 11, 10, 17, 0));
    }
}