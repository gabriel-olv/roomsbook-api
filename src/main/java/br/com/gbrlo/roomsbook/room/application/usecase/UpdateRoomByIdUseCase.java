package br.com.gbrlo.roomsbook.room.application.usecase;

import br.com.gbrlo.roomsbook.room.application.model.RoomUpdate;

public interface UpdateRoomByIdUseCase {
    void execute(Long roomId, RoomUpdate roomUpdate);
}
