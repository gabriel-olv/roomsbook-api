package br.com.gbrlo.roomsbook.reservation.application.usecase;

import br.com.gbrlo.roomsbook.common.domain.pagination.PageParam;
import br.com.gbrlo.roomsbook.common.domain.pagination.PageResult;
import br.com.gbrlo.roomsbook.reservation.application.model.ReservationSummary;

public interface GetAllReservationsUseCase {
    PageResult<ReservationSummary> execute(PageParam pageParam);
}
