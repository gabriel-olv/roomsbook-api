package br.com.gbrlo.roomsbook.room.infrastructure.transactional;

import br.com.gbrlo.roomsbook.room.application.model.RoomSummary;
import br.com.gbrlo.roomsbook.room.application.usecase.GetRoomByIdUseCase;
import br.com.gbrlo.roomsbook.room.domain.repository.RoomRepository;
import org.springframework.stereotype.Component;
import org.springframework.transaction.annotation.Transactional;

@Component
public class TransactionalGetRoomById extends GetRoomByIdUseCase {

    public TransactionalGetRoomById(RoomRepository roomRepository) {
        super(roomRepository);
    }

    @Override
    @Transactional(readOnly = true)
    public RoomSummary execute(Long roomId) {
        return super.execute(roomId);
    }
}
