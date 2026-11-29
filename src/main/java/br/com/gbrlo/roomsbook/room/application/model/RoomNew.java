package br.com.gbrlo.roomsbook.room.application.model;

import br.com.gbrlo.roomsbook.room.domain.model.Room;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import org.hibernate.validator.constraints.Length;

public record RoomNew(
        @NotBlank(message = "Name is required")
        @Length(max = 50, message = "Name has max length = {max}")
        String name,

        @NotNull(message = "Number is required")
        Integer number,

        @NotNull(message = "Capacity is required")
        Integer capacity) {

    public Room toRoom() {
        return new Room(null, name, number, capacity);
    }
}
