package br.com.gbrlo.roomsbook.room.application.model;

import org.hibernate.validator.constraints.Length;

public record RoomUpdate(
        @Length(max = 50, message = "Name has max length = {max}")
        String name) {
}
