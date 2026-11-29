package br.com.gbrlo.roomsbook.reservation.domain.model;

import br.com.gbrlo.roomsbook.reservation.domain.exception.ReservationBusinessException;
import org.junit.jupiter.api.Test;

import java.time.LocalDateTime;

import static org.assertj.core.api.Assertions.assertThatThrownBy;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotNull;

class ReservationTest {

    @Test
    void shouldCreateAReservationSuccessfully() {
        var checkIn = LocalDateTime.of(2026, 11, 22, 10, 0);
        var checkOut = LocalDateTime.of(2026, 11, 22, 11, 30);
        var status = ReservationStatus.ACTIVE;
        var reservation = new Reservation(1L, 2L, 10L, LocalDateTime.now(), checkIn, checkOut, status);

        assertNotNull(reservation);
        assertEquals(1L, reservation.getId());
        assertEquals(2L, reservation.getRoomId());
        assertEquals(10L, reservation.getUserId());
        assertEquals(10L, reservation.getUserId());
        assertEquals(LocalDateTime.of(2026, 11, 22, 10, 0), reservation.getCheckIn());
        assertEquals(LocalDateTime.of(2026, 11, 22, 11, 30), reservation.getCheckOut());
    }

    @Test
    void shouldThrowWhenCheckOutIsEqualOrBeforeCheckIn() {
        var createdAt = LocalDateTime.now();
        var checkIn = LocalDateTime.of(2026, 11, 22, 10, 0);
        var checkOut1 = LocalDateTime.of(2026, 11, 22, 10, 0);
        var checkOut2 = LocalDateTime.of(2026, 11, 22, 9, 0);
        var status = ReservationStatus.ACTIVE;

        assertThatThrownBy(() -> new Reservation(1L, 2L, 10L, createdAt, checkIn, checkOut1, status))
                .isInstanceOf(ReservationBusinessException.class)
                .message().isEqualTo("Check-out must be after check-in.");

        assertThatThrownBy(() -> new Reservation(1L, 2L, 10L, createdAt, checkIn, checkOut2, status))
                .isInstanceOf(ReservationBusinessException.class)
                .message().isEqualTo("Check-out must be after check-in.");
    }

    @Test
    void shouldCancelAReservation() {
        var createdAt = LocalDateTime.now();
        var checkIn = LocalDateTime.of(2026, 11, 22, 10, 0);
        var checkOut = LocalDateTime.of(2026, 11, 22, 11, 30);
        var status = ReservationStatus.ACTIVE;
        var reservation = new Reservation(1L, 2L, 10L, createdAt, checkIn, checkOut, status);

        reservation.cancel();

        assertEquals(ReservationStatus.CANCELLED, reservation.getStatus());
    }

    @Test
    void shouldThrowWhenCancelNonActiveReservation() {
        var createdAt = LocalDateTime.now();
        var checkIn = LocalDateTime.of(2026, 11, 22, 10, 0);
        var checkOut = LocalDateTime.of(2026, 11, 22, 11, 30);
        var status = ReservationStatus.ACTIVE;
        var reservation = new Reservation(1L, 2L, 10L, createdAt, checkIn, checkOut, status);
        reservation.complete();

        assertThatThrownBy(reservation::cancel)
                .isInstanceOf(ReservationBusinessException.class)
                .message().isEqualTo("Cannot cancel a reservation when it is not active.");
    }

    @Test
    void shouldCompleteAReservation() {
        var createdAt = LocalDateTime.now();
        var checkIn = LocalDateTime.of(2026, 11, 22, 10, 0);
        var checkOut = LocalDateTime.of(2026, 11, 22, 11, 30);
        var status = ReservationStatus.ACTIVE;
        var reservation = new Reservation(1L, 2L, 10L, createdAt, checkIn, checkOut, status);

        reservation.complete();

        assertEquals(ReservationStatus.COMPLETED, reservation.getStatus());
    }

    @Test
    void shouldThrowWhenCompleteANonActiveReservation() {
        var createdAt = LocalDateTime.now();
        var checkIn = LocalDateTime.of(2026, 11, 22, 10, 0);
        var checkOut = LocalDateTime.of(2026, 11, 22, 11, 30);
        var status = ReservationStatus.ACTIVE;
        var reservation = new Reservation(1L, 2L, 10L, createdAt, checkIn, checkOut, status);
        reservation.cancel();

        assertThatThrownBy(reservation::complete)
                .isInstanceOf(ReservationBusinessException.class)
                .message().isEqualTo("Cannot complete a reservation when it is not active.");

    }
}