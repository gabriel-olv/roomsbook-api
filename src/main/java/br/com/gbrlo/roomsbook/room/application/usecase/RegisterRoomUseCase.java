package br.com.gbrlo.roomsbook.room.application.usecase;

import br.com.gbrlo.roomsbook.room.application.model.RoomNew;
import br.com.gbrlo.roomsbook.room.application.model.RoomSummary;
import br.com.gbrlo.roomsbook.room.domain.repository.RoomRepository;

public class RegisterRoomUseCase {

    private final RoomRepository roomRepository;

    public RegisterRoomUseCase(RoomRepository roomRepository) {
        this.roomRepository = roomRepository;
    }

    public RoomSummary execute(RoomNew roomRegister) {
        var room = roomRepository.save(roomRegister.toRoom());
        return RoomSummary.from(room);
    }
}
