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

import java.lang.reflect.Field;

import static org.junit.jupiter.api.Assertions.*;

@SpringBootTest
@Import({TestcontainersConfig.class, RoomRepositoryAdapter.class})
class ActivateRoomUseCaseTest {

    @Autowired
    private RoomRepository roomRepository;

    @Autowired
    private ActivateRoomUseCase activateRoomUseCase;

    private static Long inativeRoomId;

    @BeforeAll
    static void setUp(@Autowired RoomRepository roomRepository) throws NoSuchFieldException, IllegalAccessException {
        var room = new Room(null, "Overnight room", 501, 3); // by default active is true
        deactivateByReflection(room); // deactivate
        inativeRoomId = roomRepository.save(room).getId(); // than save
    }

    @Test
    void shouldActivateRoom() {
        activateRoomUseCase.execute(inativeRoomId);

        var retrieved = roomRepository.findById(inativeRoomId).orElse(null);

        assertNotNull(retrieved);
        assertEquals(true, retrieved.isActive());
    }

    private static void deactivateByReflection(Room room) throws NoSuchFieldException, IllegalAccessException {
        var activeField = Room.class.getDeclaredField("active");
        activeField.setAccessible(true);
        activeField.set(room, Boolean.FALSE);
    }

//    @Test
//    void shouldRollbackWhenThrowException() {
//        assertThrows(RuntimeException.class, () -> activateRoomUseCase.execute(roomId));
//        var retrieve = roomRepository.findById(roomId).orElse(null);
//
//        assertNotNull(retrieve);
//        assertEquals(false, retrieve.isActive());
//    }
}