package br.com.gbrlo.roomsbook.common.presentation.exception;

import br.com.gbrlo.roomsbook.common.presentation.exception.model.FieldValidation;
import br.com.gbrlo.roomsbook.reservation.domain.exception.ReservationBusinessException;
import br.com.gbrlo.roomsbook.room.domain.exception.RoomNotFoundException;
import br.com.gbrlo.roomsbook.security.domain.exception.InvalidCredentialsException;
import br.com.gbrlo.roomsbook.user.domain.exception.UserNotFoundException;
import jakarta.servlet.http.HttpServletRequest;
import org.springframework.http.HttpStatus;
import org.springframework.http.ProblemDetail;
import org.springframework.http.ResponseEntity;
import org.springframework.http.converter.HttpMessageNotReadableException;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.MissingServletRequestParameterException;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

import java.net.URI;
import java.time.Instant;

import static org.springframework.http.ResponseEntity.status;

@RestControllerAdvice
public class GlobalExceptionHandler {

    @ExceptionHandler(MethodArgumentNotValidException.class)
    ResponseEntity<ProblemDetail> handleArgumentNotValid(MethodArgumentNotValidException ex, HttpServletRequest req) {
        var erros = ex.getFieldErrors().stream()
                .map(fieldError ->
                    new FieldValidation(fieldError.getField(), fieldError.getDefaultMessage())
                )
                .toList();

        var problem = ProblemDetail.forStatusAndDetail(HttpStatus.BAD_REQUEST, "Validation error");
        problem.setProperty("timestamp", Instant.now());
        problem.setInstance(URI.create(req.getRequestURI()));
        problem.setProperty("errors", erros);
        return status(problem.getStatus()).body(problem);
    }

    @ExceptionHandler(HttpMessageNotReadableException.class)
    ResponseEntity<ProblemDetail> handleMessageNotReadable(HttpMessageNotReadableException ex, HttpServletRequest req) {
        var problem = ProblemDetail.forStatusAndDetail(HttpStatus.BAD_REQUEST, "Failed to read request body");
        problem.setProperty("timestamp", Instant.now());
        problem.setInstance(URI.create(req.getRequestURI()));
        return status(problem.getStatus()).body(problem);
    }

    @ExceptionHandler(MissingServletRequestParameterException.class)
    ResponseEntity<ProblemDetail> handleMissingRequestParameter(MissingServletRequestParameterException ex, HttpServletRequest req) {
        var problem = ProblemDetail.forStatusAndDetail(HttpStatus.BAD_REQUEST, ex.getMessage());
        problem.setProperty("timestamp", Instant.now());
        problem.setInstance(URI.create(req.getRequestURI()));
        return status(problem.getStatus()).body(problem);
    }

    @ExceptionHandler(UserNotFoundException.class)
    ResponseEntity<ProblemDetail> handleUserNotFound(UserNotFoundException ex, HttpServletRequest req) {
        var problem = ProblemDetail.forStatusAndDetail(HttpStatus.NOT_FOUND, ex.getMessage());
        problem.setProperty("timestamp", Instant.now());
        problem.setInstance(URI.create(req.getRequestURI()));
        return status(problem.getStatus()).body(problem);
    }

    @ExceptionHandler(RoomNotFoundException.class)
    ResponseEntity<ProblemDetail> handleRoomNotFound(RoomNotFoundException ex, HttpServletRequest req) {
        var problem = ProblemDetail.forStatusAndDetail(HttpStatus.NOT_FOUND, ex.getMessage());
        problem.setProperty("timestamp", Instant.now());
        problem.setInstance(URI.create(req.getRequestURI()));
        return status(problem.getStatus()).body(problem);
    }

    @ExceptionHandler(ReservationBusinessException.class)
    ResponseEntity<ProblemDetail> handleReservationBusiness(ReservationBusinessException ex, HttpServletRequest req) {
        var problem = ProblemDetail.forStatusAndDetail(HttpStatus.BAD_REQUEST, ex.getMessage());
        problem.setProperty("timestamp", Instant.now());
        problem.setInstance(URI.create(req.getRequestURI()));
        return status(problem.getStatus()).body(problem);
    }

    @ExceptionHandler(InvalidCredentialsException.class)
    ResponseEntity<ProblemDetail> handleInvalidCredentials(InvalidCredentialsException ex, HttpServletRequest req) {
        var problem = ProblemDetail.forStatusAndDetail(HttpStatus.UNAUTHORIZED, ex.getMessage());
        problem.setProperty("timestamp", Instant.now());
        problem.setInstance(URI.create(req.getRequestURI()));
        return status(problem.getStatus()).body(problem);
    }

    @ExceptionHandler(Exception.class)
    ResponseEntity<ProblemDetail> handleGeneric(Exception ex, HttpServletRequest req) {
        var problem = ProblemDetail.forStatusAndDetail(HttpStatus.INTERNAL_SERVER_ERROR, ex.getMessage());
        problem.setProperty("timestamp", Instant.now());
        problem.setInstance(URI.create(req.getRequestURI()));
        return status(problem.getStatus()).body(problem);
    }
}
