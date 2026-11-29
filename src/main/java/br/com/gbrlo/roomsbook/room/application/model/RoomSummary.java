package br.com.gbrlo.roomsbook.room.application.model;

import br.com.gbrlo.roomsbook.room.domain.model.Room;

public record RoomSummary(Long id, String name, Integer capacity, Boolean active) {
    public static RoomSummary from(Room room) {
        return new RoomSummary(room.getId(), room.getName(), room.getCapacity(), room.isActive());
    }
}
