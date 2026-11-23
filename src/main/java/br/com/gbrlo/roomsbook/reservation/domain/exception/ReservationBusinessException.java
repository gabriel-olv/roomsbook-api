package br.com.gbrlo.roomsbook.reservation.domain.exception;

public class ReservationBusinessException extends RuntimeException {
    public ReservationBusinessException(String message) {
        super(message);
    }
}
