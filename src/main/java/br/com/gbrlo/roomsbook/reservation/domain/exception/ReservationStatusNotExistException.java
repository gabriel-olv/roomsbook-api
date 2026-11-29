package br.com.gbrlo.roomsbook.reservation.domain.exception;

public class ReservationStatusNotExistException extends RuntimeException {
    public ReservationStatusNotExistException(Integer code) {
        super("Reservation status not exists with code = " + code);
    }
}
