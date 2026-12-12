package br.com.gbrlo.roomsbook.reservation.infrastructure.persistence;

import br.com.gbrlo.roomsbook.common.domain.pagination.PageParam;
import br.com.gbrlo.roomsbook.common.domain.pagination.PageParamOrder;
import br.com.gbrlo.roomsbook.config.TestcontainersConfig;
import br.com.gbrlo.roomsbook.reservation.domain.model.Reservation;
import br.com.gbrlo.roomsbook.reservation.domain.model.ReservationStatus;
import br.com.gbrlo.roomsbook.reservation.domain.repository.ReservationRepository;
import br.com.gbrlo.roomsbook.reservation.util.ReservationConstructor;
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
import java.util.ArrayList;
import java.util.List;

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

    private List<Room> rooms = new ArrayList<>();

    @BeforeEach
    void setUp() {
        user = new User(null, "Oliver Green", "oliver@email.com", "oliver123");
        user = userRepository.save(user);

        var r1 = roomRepository.save(new Room(null, "Meeting room", 102, 10));
        var r2 = roomRepository.save(new Room(null, "Party room", 120, 500));
        var r3 = roomRepository.save(new Room(null, "Overnight room", 200, 3));
        rooms.addAll(List.of(r1, r2, r3));
    }

    @Test
    void shouldSaveAReservation() {
        var userId = user.getId();
        var roomId = rooms.getFirst().getId();
        var createdAt = LocalDateTime.now();
        var checkIn = LocalDateTime.of(2026, 11, 10, 10, 0);
        var checkOut = LocalDateTime.of(2026, 11, 10, 12, 0);
        var status = ReservationStatus.ACTIVE;
        var reservation = new Reservation(null, roomId, userId, createdAt, checkIn, checkOut, status);

        var persisted = reservationRepository.save(reservation);

        assertNotNull(persisted);
        assertNotNull(persisted.getId());
    }

    @Test
    void shouldFindAReservation() {
        var userId = user.getId();
        var roomId = rooms.getFirst().getId();
        var createdAt = LocalDateTime.now();
        var checkIn = LocalDateTime.of(2026, 11, 10, 10, 0);
        var checkOut = LocalDateTime.of(2026, 11, 10, 12, 0);
        var status = ReservationStatus.ACTIVE;
        var reservation = new Reservation(null, roomId, userId, createdAt, checkIn, checkOut, status);
        var persisted = reservationRepository.save(reservation);
        var reservationId = persisted.getId();

        var found = reservationRepository.findById(reservationId).orElse(null);

        assertNotNull(found);
        assertEquals(LocalDateTime.of(2026, 11, 10, 10, 0), found.getCheckIn());
    }

    @Test
    void shouldFindByRoomAndCheckInterval() {
        arrangeSomeReservations();

        var foundPage = reservationRepository.findByRoomIdAndCheckInterval(
                rooms.getFirst().getId(),
                LocalDateTime.of(2026, 1, 10, 7, 0),
                LocalDateTime.of(2026, 1, 10, 9, 0),
                new PageParam(0, 1, PageParamOrder.ascendingByField("id")));

        assertNotNull(foundPage);
        assertEquals(0, foundPage.page());
        assertEquals(2, foundPage.totalElements());
        assertEquals(2, foundPage.totalPages());
        assertThat(foundPage.content()).isNotEmpty();
        assertThat(foundPage.content().getFirst())
                .extracting(Reservation::getCheckIn)
                .isEqualTo(LocalDateTime.of(2026, 1, 10, 7, 0));

        var foundPage2 = reservationRepository.findByRoomIdAndCheckInterval(
                rooms.getFirst().getId(),
                LocalDateTime.of(2026, 1, 10, 7, 0),
                LocalDateTime.of(2026, 1, 10, 9, 0),
                new PageParam(1, 1, PageParamOrder.ascendingByField("id")));

        assertEquals(1, foundPage2.page());
        assertEquals(2, foundPage2.totalElements());
        assertEquals(2, foundPage2.totalPages());
        assertThat(foundPage2.content()).isNotEmpty();
        assertThat(foundPage2.content().getFirst())
                .extracting(Reservation::getCheckIn)
                .isEqualTo(LocalDateTime.of(2026, 1, 10, 8, 0));
    }



    @Test
    void shouldFindByRoomAndCheckIntervalWithoutCancelled() {
        arrangeSomeReservations();

        Reservation reservation = reservationRepository.findAll(
                        new PageParam(0, 1, PageParamOrder.ascendingByField("id")))
                .content().getFirst();
        reservation.cancel();

        reservationRepository.save(reservation);

        var foundPage = reservationRepository.findByRoomIdAndCheckInterval(
                rooms.getFirst().getId(),
                LocalDateTime.of(2026, 1, 10, 7, 0),
                LocalDateTime.of(2026, 1, 10, 9, 0),
                new PageParam(0, 1, PageParamOrder.ascendingByField("id")));

        assertNotNull(foundPage);
        assertEquals(0, foundPage.page());
        assertEquals(1, foundPage.totalElements());
        assertEquals(1, foundPage.totalPages());
        assertThat(foundPage.content()).isNotEmpty();
        assertThat(foundPage.content().getFirst())
                .extracting(Reservation::getCheckIn)
                .isEqualTo(LocalDateTime.of(2026, 1, 10, 8, 0));
    }

    private void arrangeSomeReservations() {
        var checkIn1 = LocalDateTime.of(2026, 1, 10, 7, 0);
        var checkIn2 = LocalDateTime.of(2026, 1, 10, 8, 0);
        var checkIn3 = LocalDateTime.of(2026, 1, 10, 8, 0);
        var res1 = ReservationConstructor.createActive(rooms.getFirst().getId(), user.getId(), checkIn1, 60L);
        var res2 = ReservationConstructor.createActive(rooms.getFirst().getId(), user.getId(), checkIn2, 60L);
        var res3 = ReservationConstructor.createActive(rooms.get(1).getId(), user.getId(), checkIn1, 120L);
        var res4 = ReservationConstructor.createActive(rooms.get(2).getId(), user.getId(), checkIn3, 120L);
        reservationRepository.save(res1);
        reservationRepository.save(res2);
        reservationRepository.save(res3);
        reservationRepository.save(res4);
    }

    @Test
    void shouldFindAllPaginated() {
        var userId = user.getId();
        var roomId = rooms.getFirst().getId();
        var checkIn1 = LocalDateTime.of(2026, 11, 10, 10, 0);
        var checkIn2 = LocalDateTime.of(2026, 11, 10, 13, 0);
        var checkIn3 = LocalDateTime.of(2026, 11, 10, 15, 0);
        var reservation1 = ReservationConstructor.createActive(roomId, userId, checkIn1, 120L);
        var reservation2 = ReservationConstructor.createActive(roomId, userId, checkIn2, 120L);
        var reservation3 = ReservationConstructor.createActive(roomId, userId, checkIn3, 120L);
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