package br.com.gbrlo.roomsbook.reservation.domain.model;

import br.com.gbrlo.roomsbook.reservation.domain.exception.ReservationBusinessException;

import java.time.LocalDateTime;

import static br.com.gbrlo.roomsbook.reservation.domain.model.ReservationStatus.*;

public class Reservation {

    private Long id;
    private Long roomId;
    private Long userId;
    private LocalDateTime createdAt;
    private LocalDateTime checkIn;
    private LocalDateTime checkOut;
    private Integer status;

    public Reservation(Long id,
                       Long roomId,
                       Long userId,
                       LocalDateTime createdAt,
                       LocalDateTime checkIn,
                       LocalDateTime checkOut,
                       ReservationStatus status) {
        if (checkOut.isBefore(checkIn) || checkOut.isEqual(checkIn)) {
            throw new ReservationBusinessException("Check-out must be after check-in.");
        }
        this.id = id;
        this.roomId = roomId;
        this.userId = userId;
        this.createdAt = createdAt;
        this.checkIn = checkIn;
        this.checkOut = checkOut;
        this.status = status.getCode();
    }

    public void cancel() {
        if (!ReservationStatus.from(status).equals(ACTIVE)) {
            throw new ReservationBusinessException("Cannot cancel a reservation when it is not active.");
        }
        status = CANCELLED.getCode();
    }

    public void complete() {
        if (!ReservationStatus.from(status).equals(ACTIVE)) {
            throw new ReservationBusinessException("Cannot complete a reservation when it is not active.");
        }
        status = COMPLETED.getCode();
    }

    public Long getId() {
        return id;
    }

    public Long getRoomId() {
        return roomId;
    }

    public Long getUserId() {
        return userId;
    }

    public LocalDateTime getCreatedAt() {
        return createdAt;
    }

    public LocalDateTime getCheckIn() {
        return checkIn;
    }

    public LocalDateTime getCheckOut() {
        return checkOut;
    }

    public ReservationStatus getStatus() {
        return ReservationStatus.from(status);
    }
}
