package br.com.gbrlo.roomsbook.room.application.usecase;

import br.com.gbrlo.roomsbook.config.TestcontainersConfig;
import br.com.gbrlo.roomsbook.room.domain.model.Room;
import br.com.gbrlo.roomsbook.room.domain.repository.RoomRepository;
import br.com.gbrlo.roomsbook.room.infrastructure.persistence.RoomRepositoryAdapter;
import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.context.annotation.Import;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotNull;

@SpringBootTest
@Import({TestcontainersConfig.class, RoomRepositoryAdapter.class})
class DeactivateRoomUseCaseTest {

    @Autowired
    private RoomRepository roomRepository;

    @Autowired
    private DeactivateRoomUseCase deactivateRoomUseCase;

    private static Long roomId;

    @BeforeAll
    static void setUp(@Autowired RoomRepository roomRepository) {
        var room = new Room(null, "Overnight room #02", 502, 3); // by default active is true
        roomId = roomRepository.save(room).getId();
    }

    @Test
    void shouldDeactivateRoom() throws NoSuchFieldException, IllegalAccessException {
        deactivateRoomUseCase.execute(roomId);

        var retrieved = roomRepository.findById(roomId).orElse(null);

        assertNotNull(retrieved);
        assertEquals(false, retrieved.isActive());
    }

//    @Test
//    void shouldRollbackWhenThrowException() throws NoSuchFieldException, IllegalAccessException {
//        assertThrows(RuntimeException.class, () -> deactivateRoomUseCase.execute(roomId));
//        var retrieved = roomRepository.findById(roomId).orElse(null);
//
//        assertNotNull(retrieved);
//        assertEquals(true, retrieved.isActive());
//    }
}