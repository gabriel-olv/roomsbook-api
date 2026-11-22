package br.com.gbrlo.roomsbook.room.application.usecase;

import br.com.gbrlo.roomsbook.room.application.model.RoomNew;
import br.com.gbrlo.roomsbook.room.application.model.RoomSummary;

public interface RegisterRoomUseCase {
    RoomSummary execute(RoomNew roomRegister);
}
