package br.com.gbrlo.roomsbook.room.infrastructure.transactional;

import br.com.gbrlo.roomsbook.room.application.model.RoomNew;
import br.com.gbrlo.roomsbook.room.application.model.RoomSummary;
import br.com.gbrlo.roomsbook.room.application.usecase.RegisterRoomUseCase;
import br.com.gbrlo.roomsbook.room.domain.repository.RoomRepository;
import org.springframework.stereotype.Component;
import org.springframework.transaction.annotation.Transactional;

@Component
public class TransactionalRegisterRoom extends RegisterRoomUseCase {

    public TransactionalRegisterRoom(RoomRepository roomRepository) {
        super(roomRepository);
    }

    @Override
    @Transactional
    public RoomSummary execute(RoomNew roomRegister) {
        return super.execute(roomRegister);
    }
}
