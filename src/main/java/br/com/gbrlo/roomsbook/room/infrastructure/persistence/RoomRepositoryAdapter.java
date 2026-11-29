package br.com.gbrlo.roomsbook.room.infrastructure.persistence;

import br.com.gbrlo.roomsbook.common.domain.pagination.PageParam;
import br.com.gbrlo.roomsbook.common.domain.pagination.PageResult;
import br.com.gbrlo.roomsbook.room.domain.model.Room;
import br.com.gbrlo.roomsbook.room.domain.repository.RoomRepository;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.stereotype.Repository;

import java.util.Optional;

import static br.com.gbrlo.roomsbook.common.infrastructure.util.SpringDataPaginationConverter.getSortDirection;
import static br.com.gbrlo.roomsbook.common.infrastructure.util.SpringDataPaginationConverter.pageResultOf;

@Repository
public class RoomRepositoryAdapter implements RoomRepository {

    private final RoomJpaRepository roomJpaRepository;

    public RoomRepositoryAdapter(RoomJpaRepository roomJpaRepository) {
        this.roomJpaRepository = roomJpaRepository;
    }

    @Override
    public Room save(Room room) {
        var entity = roomJpaRepository.save(toEntity(room));
        return toRoom(entity);
    }

    @Override
    public Optional<Room> findById(Long roomId) {
        var entity = roomJpaRepository.findById(roomId);
        return entity.map(this::toRoom);
    }

    @Override
    public PageResult<Room> findAll(PageParam pageParam) {
        Sort.Direction direction = getSortDirection(pageParam.order());
        Pageable pageable = PageRequest.of(pageParam.page(), pageParam.size(), direction, pageParam.order().field());

        Page<RoomJpaEntity> entityPage = roomJpaRepository.findAll(pageable);

        return pageResultOf(entityPage, this::toRoom);
    }

    @Override
    public void delete(Long roomId) {
        roomJpaRepository.deleteById(roomId);
    }

    private RoomJpaEntity toEntity(Room room) {
        return new RoomJpaEntity(room.getId(), room.getName(), room.getNumber(), room.getCapacity(), room.isActive());
    }

    private Room toRoom(RoomJpaEntity roomJpaEntity) {
        var room = new Room(
                roomJpaEntity.getId(),
                roomJpaEntity.getName(),
                roomJpaEntity.getNumber(),
                roomJpaEntity.getCapacity());

        if (!roomJpaEntity.isActive()) {
            room.deactivate();
        }
        return room;
    }
}
