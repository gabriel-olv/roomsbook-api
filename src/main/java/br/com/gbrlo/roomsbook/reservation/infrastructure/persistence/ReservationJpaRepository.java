package br.com.gbrlo.roomsbook.reservation.infrastructure.persistence;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

import java.time.LocalDateTime;

public interface ReservationJpaRepository extends JpaRepository<ReservationJpaEntity, Long> {

    @Query("select r from ReservationJpaEntity r " +
            "where r.roomId = :roomId " +
            "and r.status = 1" +
            "and r.checkIn < :checkOut " +
            "and r.checkOut > :checkIn")
    Page<ReservationJpaEntity> findByRoomIdAndCheckInterval(Long roomId, LocalDateTime checkIn, LocalDateTime checkOut, Pageable pageable);

    @Query("""
            select case when count(r) > 0 then true else false end
                from ReservationJpaEntity r
            where r.roomId = :roomId
                and r.status = 1
                and r.checkIn < :checkOut
                and r.checkOut > :checkIn""")
    boolean existsReservationWithConflict(Long roomId, LocalDateTime checkIn, LocalDateTime checkOut);
}
