package br.com.gbrlo.roomsbook.reservation.infrastructure.transaction;

import br.com.gbrlo.roomsbook.common.domain.pagination.PageParam;
import br.com.gbrlo.roomsbook.common.domain.pagination.PageResult;
import br.com.gbrlo.roomsbook.reservation.application.model.CheckInterval;
import br.com.gbrlo.roomsbook.reservation.application.model.ReservationSummary;
import br.com.gbrlo.roomsbook.reservation.application.usecase.GetReservationsByRoomIdAndCheckIntervalUseCase;
import br.com.gbrlo.roomsbook.reservation.domain.repository.ReservationRepository;
import org.springframework.stereotype.Component;
import org.springframework.transaction.annotation.Transactional;

@Component
public class TransactionalGetReservationByRoomIdAndCheckInterval extends GetReservationsByRoomIdAndCheckIntervalUseCase {

    public TransactionalGetReservationByRoomIdAndCheckInterval(ReservationRepository reservationRepository) {
        super(reservationRepository);
    }

    @Override
    @Transactional(readOnly = true)
    public PageResult<ReservationSummary> execute(Long roomId, CheckInterval checkInterval, PageParam pageParam) {
        return super.execute(roomId, checkInterval, pageParam);
    }
}
