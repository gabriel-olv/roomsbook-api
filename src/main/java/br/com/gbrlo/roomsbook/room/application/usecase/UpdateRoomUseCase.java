package br.com.gbrlo.roomsbook.room.application.usecase;

import br.com.gbrlo.roomsbook.room.application.model.RoomUpdate;

public interface UpdateRoomUseCase {
    void execute(RoomUpdate roomUpdate);
}
