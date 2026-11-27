package br.com.gbrlo.roomsbook.room.application.usecase;

import br.com.gbrlo.roomsbook.config.TestcontainersConfig;
import br.com.gbrlo.roomsbook.room.application.model.RoomUpdate;
import br.com.gbrlo.roomsbook.room.domain.exception.RoomNotFoundException;
import br.com.gbrlo.roomsbook.room.domain.model.Room;
import br.com.gbrlo.roomsbook.room.domain.repository.RoomRepository;
import br.com.gbrlo.roomsbook.room.infrastructure.persistence.RoomRepositoryAdapter;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.data.jpa.test.autoconfigure.DataJpaTest;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.context.annotation.Import;

import static org.assertj.core.api.Assertions.assertThatThrownBy;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotNull;

@SpringBootTest
@Import({TestcontainersConfig.class, RoomRepositoryAdapter.class})
class UpdateRoomByIdUseCaseTest {

    @Autowired
    private UpdateRoomByIdUseCase updateRoomByIdUseCase;

    @Autowired
    private RoomRepository roomRepository;

    @Test
    void shouldUpdateARoom() {
        var roomId = roomRepository.save(new Room(null, "Party room", 110, 500)).getId();

        updateRoomByIdUseCase.execute(roomId, new RoomUpdate("Shows room"));
        var retrieved = roomRepository.findById(roomId).orElse(null);

        assertNotNull(retrieved);
        assertEquals("Shows room", retrieved.getName());
    }

    @Test
    void shouldThrowWhenDoesNotExist() {
        roomRepository.save(new Room(null, "Party room", 110, 500));
        var notExistentId = Long.MAX_VALUE;

        assertThatThrownBy(() -> updateRoomByIdUseCase.execute(notExistentId, new RoomUpdate("Shows room")))
                .isInstanceOf(RoomNotFoundException.class)
                .message().isEqualTo("Room not found with id " + notExistentId + ".");
    }
}