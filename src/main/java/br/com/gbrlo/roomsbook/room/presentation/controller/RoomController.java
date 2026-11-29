package br.com.gbrlo.roomsbook.room.presentation.controller;

import br.com.gbrlo.roomsbook.common.domain.pagination.PageParam;
import br.com.gbrlo.roomsbook.common.domain.pagination.PageResult;
import br.com.gbrlo.roomsbook.room.application.model.RoomNew;
import br.com.gbrlo.roomsbook.room.application.model.RoomSummary;
import br.com.gbrlo.roomsbook.room.application.model.RoomUpdate;
import br.com.gbrlo.roomsbook.room.application.usecase.*;
import jakarta.validation.Valid;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.support.ServletUriComponentsBuilder;

import static org.springframework.http.ResponseEntity.*;

@RestController
@RequestMapping(value = "/rooms", version = "v1")
public class RoomController {

    private final RegisterRoomUseCase registerRoomUseCase;
    private final GetAllRoomsUseCase getAllRoomsUseCase;
    private final GetRoomByIdUseCase getRoomByIdUseCase;
    private final UpdateRoomByIdUseCase updateRoomByIdUseCase;
    private final ActivateRoomUseCase activateRoomUseCase;
    private final DeactivateRoomUseCase deactivateRoomUseCase;

    public RoomController(RegisterRoomUseCase registerRoomUseCase,
                          GetAllRoomsUseCase getAllRoomsUseCase,
                          GetRoomByIdUseCase getRoomByIdUseCase,
                          UpdateRoomByIdUseCase updateRoomByIdUseCase,
                          ActivateRoomUseCase activateRoomUseCase,
                          DeactivateRoomUseCase deactivateRoomUseCase) {
        this.registerRoomUseCase = registerRoomUseCase;
        this.getAllRoomsUseCase = getAllRoomsUseCase;
        this.getRoomByIdUseCase = getRoomByIdUseCase;
        this.updateRoomByIdUseCase = updateRoomByIdUseCase;
        this.activateRoomUseCase = activateRoomUseCase;
        this.deactivateRoomUseCase = deactivateRoomUseCase;
    }

    @PostMapping
    public ResponseEntity<Void> register(@RequestBody @Valid RoomNew roomNew) {
        var roomSummary = registerRoomUseCase.execute(roomNew);
        var uri = ServletUriComponentsBuilder.fromCurrentRequestUri()
                .path("/{id}")
                .buildAndExpand(roomSummary.id())
                .toUri();
        return created(uri).build();
    }

    @GetMapping
    public ResponseEntity<PageResult<RoomSummary>> getAll(@ModelAttribute @Valid PageParam pageParam) {
        var pageResult = getAllRoomsUseCase.execute(pageParam);
        return ok(pageResult);
    }

    @GetMapping("/{id}")
    public ResponseEntity<RoomSummary> getById(@PathVariable Long id) {
        var roomSummary = getRoomByIdUseCase.execute(id);
        return ok(roomSummary);
    }

    @PutMapping("/{id}")
    public ResponseEntity<Void> update(@PathVariable Long id, @RequestBody @Valid RoomUpdate roomUpdate) {
        updateRoomByIdUseCase.execute(id, roomUpdate);
        return noContent().build();
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> delete(@PathVariable Long id) {
        deactivateRoomUseCase.execute(id);
        return noContent().build();
    }

    @PatchMapping("/{id}/activate")
    public ResponseEntity<Void> activate(@PathVariable Long id) {
        activateRoomUseCase.execute(id);
        return noContent().build();
    }
}
