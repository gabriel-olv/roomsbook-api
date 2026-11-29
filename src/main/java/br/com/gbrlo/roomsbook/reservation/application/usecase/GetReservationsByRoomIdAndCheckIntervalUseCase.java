package br.com.gbrlo.roomsbook.reservation.application.usecase;

import br.com.gbrlo.roomsbook.common.domain.pagination.PageParam;
import br.com.gbrlo.roomsbook.common.domain.pagination.PageResult;
import br.com.gbrlo.roomsbook.reservation.application.model.CheckInterval;
import br.com.gbrlo.roomsbook.reservation.application.model.ReservationSummary;
import br.com.gbrlo.roomsbook.reservation.domain.repository.ReservationRepository;

public class GetReservationsByRoomIdAndCheckIntervalUseCase {

    private final ReservationRepository reservationRepository;

    public GetReservationsByRoomIdAndCheckIntervalUseCase(ReservationRepository reservationRepository) {
        this.reservationRepository = reservationRepository;
    }

    public PageResult<ReservationSummary> execute(Long roomId, CheckInterval checkInterval, PageParam pageParam) {
         var entityPage = reservationRepository
                 .findByRoomIdAndCheckInterval(roomId, checkInterval.checkIn(), checkInterval.checkOut(), pageParam);
         return PageResult.parse(entityPage, ReservationSummary::from);
    }
}
