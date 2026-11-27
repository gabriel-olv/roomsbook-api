package br.com.gbrlo.roomsbook.room.application.usecase;

import br.com.gbrlo.roomsbook.room.application.model.RoomUpdate;
import br.com.gbrlo.roomsbook.room.domain.exception.RoomNotFoundException;
import br.com.gbrlo.roomsbook.room.domain.repository.RoomRepository;

public class UpdateRoomByIdUseCase {

    private final RoomRepository roomRepository;

    public UpdateRoomByIdUseCase(RoomRepository roomRepository) {
        this.roomRepository = roomRepository;
    }

    public void execute(Long roomId, RoomUpdate roomUpdate) {
        var room = roomRepository.findById(roomId)
                .orElseThrow(() -> new RoomNotFoundException("Room not found with id " + roomId + "."));

        room.changeName(roomUpdate.name());
        roomRepository.save(room);
    }
}
