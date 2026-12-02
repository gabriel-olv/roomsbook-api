package br.com.gbrlo.roomsbook.reservation.presentation.controller;

import br.com.gbrlo.roomsbook.common.domain.pagination.PageParam;
import br.com.gbrlo.roomsbook.common.domain.pagination.PageResult;
import br.com.gbrlo.roomsbook.reservation.application.model.CheckInterval;
import br.com.gbrlo.roomsbook.reservation.application.model.ReservationNew;
import br.com.gbrlo.roomsbook.reservation.application.model.ReservationSummary;
import br.com.gbrlo.roomsbook.reservation.application.usecase.*;
import jakarta.validation.Valid;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.support.ServletUriComponentsBuilder;

import static org.springframework.http.ResponseEntity.*;

@RestController
@RequestMapping(value = "/reservations", version = "v1")
public class ReservationController {

    private final CreateReservationUseCase createReservationUseCase;
    private final GetReservationByIdUseCase getReservationByIdUseCase;
    private final CompleteReservationUseCase completeReservationUseCase;
    private final CancelReservationUseCase cancelReservationUseCase;
    private final GetReservationsByRoomIdAndCheckIntervalUseCase getReservationsByRoomIdAndCheckIntervalUseCase;

    public ReservationController(
            CreateReservationUseCase createReservationUseCase,
            GetReservationByIdUseCase getReservationByIdUseCase,
            CompleteReservationUseCase completeReservationUseCase,
            CancelReservationUseCase cancelReservationUseCase,
            GetReservationsByRoomIdAndCheckIntervalUseCase getReservationsByRoomIdAndCheckIntervalUseCase) {
        this.createReservationUseCase = createReservationUseCase;
        this.getReservationByIdUseCase = getReservationByIdUseCase;
        this.completeReservationUseCase = completeReservationUseCase;
        this.cancelReservationUseCase = cancelReservationUseCase;
        this.getReservationsByRoomIdAndCheckIntervalUseCase = getReservationsByRoomIdAndCheckIntervalUseCase;
    }

    @PostMapping
    public ResponseEntity<Void> create(@RequestBody @Valid ReservationNew reservationNew) {
        var reservationSummary = createReservationUseCase.execute(reservationNew);
        var uri = ServletUriComponentsBuilder.fromCurrentRequestUri().path("/{id}")
                .buildAndExpand(reservationSummary.id())
                .toUri();
        return created(uri).build();
    }

    @GetMapping("/{id}")
    public ResponseEntity<ReservationSummary> getById(@PathVariable Long id) {
        var reservationSummary = getReservationByIdUseCase.execute(id);
        return ok(reservationSummary);
    }

    @PatchMapping("/{id}/complete")
    public ResponseEntity<Void> complete(@PathVariable Long id) {
        completeReservationUseCase.execute(id);
        return noContent().build();
    }

    @PatchMapping("/{id}/cancel")
    public ResponseEntity<Void> cancel(@PathVariable Long id) {
        cancelReservationUseCase.execute(id);
        return noContent().build();
    }

    @GetMapping
    public ResponseEntity<PageResult<ReservationSummary>> getAllByRoomAndCheckInterval(@RequestParam Long roomId,
                                                                                       @ModelAttribute @Valid CheckInterval interval,
                                                                                       @ModelAttribute @Valid PageParam pageParam) {
        var pageResult = getReservationsByRoomIdAndCheckIntervalUseCase.execute(roomId, interval, pageParam);
        return ok(pageResult);
    }
}
