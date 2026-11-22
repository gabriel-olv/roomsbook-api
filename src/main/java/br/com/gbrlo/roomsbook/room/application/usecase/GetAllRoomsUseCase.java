package br.com.gbrlo.roomsbook.room.application.usecase;

import br.com.gbrlo.roomsbook.room.domain.model.Room;

public interface GetAllRoomsUseCase {
    Iterable<Room> execute();
}
