package br.com.gbrlo.roomsbook.reservation.domain.model;

import br.com.gbrlo.roomsbook.reservation.domain.exception.ReservationStatusNotExistException;

import java.util.Objects;
import java.util.stream.Stream;

public enum ReservationStatus {
    ACTIVE(1, "Active"),
    CANCELLED(2, "Cancelled"),
    COMPLETED(3, "Completed");

    private final int code;
    private final String description;

    ReservationStatus(int code, String description) {
        this.code = code;
        this.description = description;
    }

    public int getCode() {
        return code;
    }

    public String getDescription() {
        return description;
    }

    public static ReservationStatus from(Integer code) {
        return Stream.of(values())
                .filter(status -> Objects.equals(status.getCode(), code))
                .findFirst()
                .orElseThrow(() -> new ReservationStatusNotExistException(code));
    }
}
