package br.com.gbrlo.roomsbook.room.domain.model;

import br.com.gbrlo.roomsbook.room.domain.exception.RoomCapacityException;
import org.junit.jupiter.api.Test;

import static org.assertj.core.api.Assertions.assertThatThrownBy;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotNull;

class RoomTest {

    @Test
    void shouldCreateARoomSuccessfully() {
        var room = new Room(1L, "Meeting room", 101, 10);
        assertNotNull(room);
        assertEquals(1L, room.getId());
        assertEquals("Meeting room", room.getName());
        assertEquals(101, room.getNumber());
        assertEquals(10, room.getCapacity());
    }

    @Test
    void shouldThrowWhenRoomCapacityIsNotPositive() {
        assertThatThrownBy(() -> new Room(1L, "Meeting room", 101, 0))
                .isInstanceOf(RoomCapacityException.class)
                .message().isEqualTo("Room capacity must be positive.");
    }

    @Test
    void shouldChangeARoomName() {
        var room = new Room(1L, "Meeting room", 101, 10);

        room.changeName("Meeting room #01");

        assertEquals("Meeting room #01", room.getName());
    }

    @Test
    void shouldDeactivateARoom() {
        var room = new Room(1L, "Meeting room", 101, 10);

        room.deactivate();

        assertEquals(false, room.isActive());
    }

    @Test
    void shouldActivateARoom() {
        var room = new Room(1L, "Meeting room", 101, 10);
        room.deactivate();

        room.activate();

        assertEquals(true, room.isActive());
    }
}