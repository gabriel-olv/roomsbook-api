package br.com.gbrlo.roomsbook.room.domain.repository;

import br.com.gbrlo.roomsbook.common.domain.pagination.PageParam;
import br.com.gbrlo.roomsbook.common.domain.pagination.PageResult;
import br.com.gbrlo.roomsbook.room.domain.model.Room;

import java.util.Optional;

public interface RoomRepository {

    Room save(Room room);

    Optional<Room> findById(Long roomId);

    PageResult<Room> findAll(PageParam pageParam);

    void delete(Long roomId);
}
