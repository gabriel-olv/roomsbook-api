package br.com.gbrlo.roomsbook.room.infrastructure.transactional;

import br.com.gbrlo.roomsbook.room.application.model.RoomUpdate;
import br.com.gbrlo.roomsbook.room.application.usecase.UpdateRoomByIdUseCase;
import br.com.gbrlo.roomsbook.room.domain.repository.RoomRepository;
import org.springframework.stereotype.Component;
import org.springframework.transaction.annotation.Transactional;

@Component
public class TransactionalUpdateRoom extends UpdateRoomByIdUseCase {

    public TransactionalUpdateRoom(RoomRepository roomRepository) {
        super(roomRepository);
    }

    @Override
    @Transactional
    public void execute(Long roomId, RoomUpdate roomUpdate) {
        super.execute(roomId, roomUpdate);
    }
}
