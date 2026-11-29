package br.com.gbrlo.roomsbook.room.application.usecase;

import br.com.gbrlo.roomsbook.config.TestcontainersConfig;
import br.com.gbrlo.roomsbook.room.domain.exception.RoomNotFoundException;
import br.com.gbrlo.roomsbook.room.domain.model.Room;
import br.com.gbrlo.roomsbook.room.domain.repository.RoomRepository;
import br.com.gbrlo.roomsbook.room.infrastructure.persistence.RoomRepositoryAdapter;
import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.context.annotation.Import;

import static org.assertj.core.api.Assertions.assertThatThrownBy;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotNull;

@SpringBootTest
@Import({TestcontainersConfig.class, RoomRepositoryAdapter.class})
class GetRoomByIdUseCaseTest {

    @Autowired
    private GetRoomByIdUseCase getRoomByIdUseCase;

    private static Long roomId;

    @BeforeAll
    static void setUp(@Autowired RoomRepository roomRepository) {
        roomId = roomRepository.save(new Room(null, "Meeting room", 100, 30)).getId();
    }

    @Test
    void shouldGetRoomById() {
        var roomSummary = getRoomByIdUseCase.execute(roomId);

        assertNotNull(roomSummary);
        assertEquals("Meeting room", roomSummary.name());
    }

    @Test
    void shouldThrowWhenDoesNotExist() {
        var notExistentId = Long.MAX_VALUE;

        assertThatThrownBy(() -> getRoomByIdUseCase.execute(notExistentId))
                .isInstanceOf(RoomNotFoundException.class)
                .message().isEqualTo("Room not found with id " + notExistentId + ".");
    }
}