package br.com.gbrlo.roomsbook.room.domain.exception;

public class RoomCapacityException extends RuntimeException {
    public RoomCapacityException(String message) {
        super(message);
    }
}
