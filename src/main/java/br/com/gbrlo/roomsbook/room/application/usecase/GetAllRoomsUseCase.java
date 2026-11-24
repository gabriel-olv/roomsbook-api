package br.com.gbrlo.roomsbook.room.application.usecase;

import br.com.gbrlo.roomsbook.common.domain.pagination.PageParam;
import br.com.gbrlo.roomsbook.common.domain.pagination.PageResult;
import br.com.gbrlo.roomsbook.room.application.model.RoomSummary;

public interface GetAllRoomsUseCase {
    PageResult<RoomSummary> execute(PageParam pageParam);
}
