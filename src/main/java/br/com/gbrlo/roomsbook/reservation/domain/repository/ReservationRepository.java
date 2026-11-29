package br.com.gbrlo.roomsbook.reservation.domain.repository;

import br.com.gbrlo.roomsbook.common.domain.pagination.PageParam;
import br.com.gbrlo.roomsbook.common.domain.pagination.PageResult;
import br.com.gbrlo.roomsbook.reservation.domain.model.Reservation;

import java.time.LocalDateTime;
import java.util.Optional;

public interface ReservationRepository {

    Reservation save(Reservation reservation);

    Optional<Reservation> findById(Long reservationId);

    boolean existsOverlappingReservation(Long roomId, LocalDateTime checkId, LocalDateTime checkOut);

    PageResult<Reservation> findByRoomIdAndCheckInterval(Long roomId, LocalDateTime checkId, LocalDateTime checkOut, PageParam pageParam);

    PageResult<Reservation> findAll(PageParam pageParam);
}
