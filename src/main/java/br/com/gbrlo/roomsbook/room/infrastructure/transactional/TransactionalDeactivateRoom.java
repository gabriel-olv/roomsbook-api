package br.com.gbrlo.roomsbook.room.infrastructure.transactional;

import br.com.gbrlo.roomsbook.room.application.usecase.DeactivateRoomUseCase;
import br.com.gbrlo.roomsbook.room.domain.repository.RoomRepository;
import org.springframework.stereotype.Component;
import org.springframework.transaction.annotation.Transactional;

@Component
public class TransactionalDeactivateRoom extends DeactivateRoomUseCase {

    public TransactionalDeactivateRoom(RoomRepository roomRepository) {
        super(roomRepository);
    }

    @Override
    @Transactional
    public void execute(Long roomId) {
        super.execute(roomId);
    }
}
