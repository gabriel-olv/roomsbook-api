package br.com.gbrlo.roomsbook.room.application.usecase;

import br.com.gbrlo.roomsbook.common.domain.pagination.PageParam;
import br.com.gbrlo.roomsbook.common.domain.pagination.PageResult;
import br.com.gbrlo.roomsbook.room.application.model.RoomSummary;
import br.com.gbrlo.roomsbook.room.domain.repository.RoomRepository;

public class GetAllRoomsUseCase {

    private final RoomRepository roomRepository;

    public GetAllRoomsUseCase(RoomRepository roomRepository) {
        this.roomRepository = roomRepository;
    }

    public PageResult<RoomSummary> execute(PageParam pageParam) {
        var page = roomRepository.findAll(pageParam);
        return PageResult.parse(page, RoomSummary::from);
    }
}
