package br.com.gbrlo.roomsbook.room.application.model;

import br.com.gbrlo.roomsbook.room.domain.model.Room;

public record RoomNew(String name, Integer number, Integer capacity) {
    public Room toRoom() {
        return new Room(null, name, number, capacity);
    }
}
