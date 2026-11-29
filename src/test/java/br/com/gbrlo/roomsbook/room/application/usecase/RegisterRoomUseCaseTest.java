package br.com.gbrlo.roomsbook.room.application.usecase;

import br.com.gbrlo.roomsbook.room.application.model.RoomNew;
import br.com.gbrlo.roomsbook.room.domain.model.Room;
import br.com.gbrlo.roomsbook.room.domain.repository.RoomRepository;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.when;

@ExtendWith(MockitoExtension.class)
class RegisterRoomUseCaseTest {

    @Mock
    private RoomRepository roomRepository;

    @InjectMocks
    private RegisterRoomUseCase registerRoomUseCase;

    @Test
    void shouldRegisterRoom() {
        when(roomRepository.save(any(Room.class)))
                .thenReturn(new Room(1L, "Meeting room", 102, 10));

        var roomSummary = registerRoomUseCase.execute(new RoomNew("Meeting room", 102, 10));

        assertNotNull(roomSummary);
        assertNotNull(roomSummary.id());
    }
}