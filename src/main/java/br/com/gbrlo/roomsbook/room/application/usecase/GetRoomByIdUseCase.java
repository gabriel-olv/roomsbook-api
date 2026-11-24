package br.com.gbrlo.roomsbook.room.application.usecase;

import br.com.gbrlo.roomsbook.room.application.model.RoomSummary;

public interface GetRoomByIdUseCase {
    RoomSummary execute(Long roomId);
}
