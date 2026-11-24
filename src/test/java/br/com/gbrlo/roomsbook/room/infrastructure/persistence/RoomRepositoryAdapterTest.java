package br.com.gbrlo.roomsbook.room.infrastructure.persistence;

import br.com.gbrlo.roomsbook.common.domain.pagination.PageParam;
import br.com.gbrlo.roomsbook.common.domain.pagination.PageParamOrder;
import br.com.gbrlo.roomsbook.config.TestcontainersConfig;
import br.com.gbrlo.roomsbook.room.domain.model.Room;
import br.com.gbrlo.roomsbook.room.domain.repository.RoomRepository;
import br.com.gbrlo.roomsbook.user.domain.model.User;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.data.jpa.test.autoconfigure.DataJpaTest;
import org.springframework.boot.jdbc.test.autoconfigure.AutoConfigureTestDatabase;
import org.springframework.context.annotation.Import;

import java.util.Arrays;

import static org.assertj.core.api.Assertions.assertThat;
import static org.junit.jupiter.api.Assertions.*;

@DataJpaTest
@Import({TestcontainersConfig.class, RoomRepositoryAdapter.class})
@AutoConfigureTestDatabase(
        replace = AutoConfigureTestDatabase.Replace.NONE
)
class RoomRepositoryAdapterTest {

    @Autowired
    private RoomRepository roomRepository;

    @Test
    void shouldSaveARoom() {
        var room = new Room(null, "Meeting room", 102, 10);

        var persisted = roomRepository.save(room);

        assertNotNull(persisted);
        assertNotNull(persisted.getId());
    }

    @Test
    void shouldFindARoom() {
        var room = new Room(null, "Meeting room", 102, 10);
        var persisted = roomRepository.save(room);
        var toFindId = persisted.getId();

        var found = roomRepository.findById(toFindId);

        assertNotNull(found);
        assertEquals("Meeting room", persisted.getName());
    }

    @Test
    void shouldFindAllPaginated() {
        var pageParam = new PageParam(0, 2, PageParamOrder.descendingByField("name"));
        var room1 = new Room(null, "Meeting room #01", 101, 10);
        var room2 = new Room(null, "Meeting room #02", 102, 10);
        var room3 = new Room(null, "Party room #01", 110, 500);
        var room4 = new Room(null, "Party room #02", 120, 500);
        saveAll(room1, room2, room3, room4);

        var pageResult = roomRepository.findAll(pageParam);

        assertEquals(0, pageResult.page());
        assertEquals(2, pageResult.size());
        assertEquals(4, pageResult.totalElements());
        assertEquals(2, pageResult.totalPages());
        assertThat(pageResult.content())
                .extracting(Room::getName)
                .containsExactly("Party room #02", "Party room #01");
    }

    private void saveAll(Room... rooms) {
        Arrays.stream(rooms).forEach(roomRepository::save);
    }

    @Test
    void shouldDeleteARoom() {
        var room = new Room(null, "Meeting room", 102, 10);
        var persisted = roomRepository.save(room);
        var toDeleteId = persisted.getId();

        roomRepository.delete(toDeleteId);

        var found = roomRepository.findById(toDeleteId).orElse(null);

        assertNull(found);
    }
}