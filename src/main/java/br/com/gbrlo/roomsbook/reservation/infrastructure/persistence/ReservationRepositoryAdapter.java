package br.com.gbrlo.roomsbook.reservation.infrastructure.persistence;

import br.com.gbrlo.roomsbook.common.domain.pagination.PageParam;
import br.com.gbrlo.roomsbook.common.domain.pagination.PageResult;
import br.com.gbrlo.roomsbook.reservation.domain.model.Reservation;
import br.com.gbrlo.roomsbook.reservation.domain.model.ReservationStatus;
import br.com.gbrlo.roomsbook.reservation.domain.repository.ReservationRepository;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.stereotype.Repository;

import java.time.LocalDateTime;
import java.util.Optional;

import static br.com.gbrlo.roomsbook.common.infrastructure.util.SpringDataPaginationConverter.getSortDirection;
import static br.com.gbrlo.roomsbook.common.infrastructure.util.SpringDataPaginationConverter.pageResultOf;

@Repository
public class ReservationRepositoryAdapter implements ReservationRepository {

    private final ReservationJpaRepository reservationJpaRepository;

    public ReservationRepositoryAdapter(ReservationJpaRepository reservationJpaRepository) {
        this.reservationJpaRepository = reservationJpaRepository;
    }

    @Override
    public Reservation save(Reservation reservation) {
        var entity = reservationJpaRepository.save(toEntity(reservation));
        return toReservation(entity);
    }

    @Override
    public Optional<Reservation> findById(Long reservationId) {
        var entity = reservationJpaRepository.findById(reservationId);
        return entity.map(this::toReservation);
    }

    @Override
    public PageResult<Reservation> findByRoomIdAndCheckInterval(Long roomId,
                                                              LocalDateTime checkId,
                                                              LocalDateTime checkOut,
                                                                PageParam pageParam) {
        Sort.Direction direction = getSortDirection(pageParam.order());
        Pageable pageable = PageRequest.of(pageParam.page(), pageParam.size(), direction, pageParam.order().field());

        var page = reservationJpaRepository.findByRoomIdAndCheckInterval(roomId, checkId, checkOut, pageable);
        return pageResultOf(page, this::toReservation);
    }

    @Override
    public boolean existsOverlappingReservation(Long roomId, LocalDateTime checkId, LocalDateTime checkOut) {
        return reservationJpaRepository.existsReservationWithConflict(roomId, checkId, checkOut);
    }

    @Override
    public PageResult<Reservation> findAll(PageParam pageParam) {
        Sort.Direction direction = getSortDirection(pageParam.order());
        Pageable pageable = PageRequest.of(pageParam.page(), pageParam.size(), direction, pageParam.order().field());

        Page<ReservationJpaEntity> entityPage = reservationJpaRepository.findAll(pageable);

        return pageResultOf(entityPage, this::toReservation);
    }

    private ReservationJpaEntity toEntity(Reservation reservation) {
        return new ReservationJpaEntity(
                reservation.getId(),
                reservation.getRoomId(),
                reservation.getUserId(),
                reservation.getCreatedAt(),
                reservation.getCheckIn(),
                reservation.getCheckOut(),
                reservation.getStatus().getCode()
        );
    }

    private Reservation toReservation(ReservationJpaEntity reservationJpaEntity) {
        return new Reservation(
                reservationJpaEntity.getId(),
                reservationJpaEntity.getRoomId(),
                reservationJpaEntity.getUserId(),
                reservationJpaEntity.getCreatedAt(),
                reservationJpaEntity.getCheckIn(),
                reservationJpaEntity.getCheckOut(),
                ReservationStatus.from(reservationJpaEntity.getStatus())
        );
    }
}
