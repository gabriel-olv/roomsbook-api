package br.com.gbrlo.roomsbook.room.application.usecase;

import br.com.gbrlo.roomsbook.room.domain.exception.RoomNotFoundException;
import br.com.gbrlo.roomsbook.room.domain.repository.RoomRepository;

public class DeactivateRoomUseCase {

    private final RoomRepository roomRepository;

    public DeactivateRoomUseCase(RoomRepository roomRepository) {
        this.roomRepository = roomRepository;
    }

    public void execute(Long roomId) {
        var room = roomRepository.findById(roomId)
                .orElseThrow(() -> new RoomNotFoundException("Room not found with id " + roomId + "."));

        room.deactivate();
        roomRepository.save(room);
    }
}
