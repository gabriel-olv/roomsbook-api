package br.com.gbrlo.roomsbook.user.presentation.controller;

import br.com.gbrlo.roomsbook.common.domain.pagination.PageParam;
import br.com.gbrlo.roomsbook.common.domain.pagination.PageResult;
import br.com.gbrlo.roomsbook.user.application.model.UserNew;
import br.com.gbrlo.roomsbook.user.application.model.UserSummary;
import br.com.gbrlo.roomsbook.user.application.model.UserUpdate;
import br.com.gbrlo.roomsbook.user.application.usecase.*;
import jakarta.validation.Valid;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.support.ServletUriComponentsBuilder;

import static org.springframework.http.ResponseEntity.*;

@RestController
@RequestMapping(value = "/users", version = "v1")
public class UserController {

    private final GetAllUsersUseCase getAllUsersUseCase;
    private final CreateUserUseCase createUserUseCase;
    private final GetUserByIdUseCase getUserByIdUseCase;
    private final UpdateUserByIdUseCase updateUserByIdUseCase;
    private final DeleteUserByIdUseCase deleteUserByIdUseCase;

    public UserController(GetAllUsersUseCase getAllUsersUseCase,
                          CreateUserUseCase createUserUseCase,
                          GetUserByIdUseCase getUserByIdUseCase,
                          UpdateUserByIdUseCase updateUserByIdUseCase,
                          DeleteUserByIdUseCase deleteUserByIdUseCase) {
        this.getAllUsersUseCase = getAllUsersUseCase;
        this.createUserUseCase = createUserUseCase;
        this.getUserByIdUseCase = getUserByIdUseCase;
        this.updateUserByIdUseCase = updateUserByIdUseCase;
        this.deleteUserByIdUseCase = deleteUserByIdUseCase;
    }

    @PostMapping
    public ResponseEntity<Void> create(@RequestBody @Valid UserNew userNew) {
        var userSummary = createUserUseCase.execute(userNew);
        var uri = ServletUriComponentsBuilder
                .fromCurrentRequestUri()
                .path("/{id}").buildAndExpand(userSummary.id()).toUri();
        return created(uri).build();
    }

    @GetMapping
    public ResponseEntity<PageResult<UserSummary>> getAll(@ModelAttribute @Valid PageParam pageParam) {
        var pageResult = getAllUsersUseCase.execute(pageParam);
        return ok(pageResult);
    }

    @GetMapping("/{id}")
    public ResponseEntity<UserSummary> getById(@PathVariable Long id) {
        var userSummary = getUserByIdUseCase.execute(id);
        return ok(userSummary);
    }

    @PutMapping("/{id}")
    public ResponseEntity<Void> update(@PathVariable Long id, @RequestBody @Valid UserUpdate userUpdate) {
        updateUserByIdUseCase.execute(id, userUpdate);
        return noContent().build();
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> delete(@PathVariable Long id) {
        deleteUserByIdUseCase.execute(id);
        return noContent().build();
    }
}
