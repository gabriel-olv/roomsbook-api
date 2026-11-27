package br.com.gbrlo.roomsbook.room.infrastructure.transactional;

import br.com.gbrlo.roomsbook.common.domain.pagination.PageParam;
import br.com.gbrlo.roomsbook.common.domain.pagination.PageResult;
import br.com.gbrlo.roomsbook.room.application.model.RoomSummary;
import br.com.gbrlo.roomsbook.room.application.usecase.GetAllRoomsUseCase;
import br.com.gbrlo.roomsbook.room.domain.repository.RoomRepository;
import org.springframework.stereotype.Component;
import org.springframework.transaction.annotation.Transactional;

@Component
public class TransactionalGetAllRooms extends GetAllRoomsUseCase {

    public TransactionalGetAllRooms(RoomRepository roomRepository) {
        super(roomRepository);
    }

    @Override
    @Transactional(readOnly = true)
    public PageResult<RoomSummary> execute(PageParam pageParam) {
        return super.execute(pageParam);
    }
}
