package br.com.gbrlo.roomsbook.security.presentation.controller;

import br.com.gbrlo.roomsbook.security.application.usecase.AuthenticationUseCase;
import br.com.gbrlo.roomsbook.security.domain.service.JwtTokenGenerator;
import br.com.gbrlo.roomsbook.security.presentation.model.AuthRequest;
import br.com.gbrlo.roomsbook.security.presentation.model.AuthResponse;
import jakarta.validation.Valid;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping(value = "/auth", version = "v1")
public class AuthenticationController {

    private final AuthenticationUseCase authenticationUseCase;
    private final JwtTokenGenerator jwtTokenGenerator;

    public AuthenticationController(AuthenticationUseCase authenticationUseCase, JwtTokenGenerator jwtTokenGenerator) {
        this.authenticationUseCase = authenticationUseCase;
        this.jwtTokenGenerator = jwtTokenGenerator;
    }

    @PostMapping
    public ResponseEntity<AuthResponse> authenticate(@RequestBody @Valid AuthRequest request) {
        var authenticationUser = authenticationUseCase.execute(request.email(), request.password());
        var token = jwtTokenGenerator.generate(authenticationUser);
        return ResponseEntity.ok(new AuthResponse(token, "Bearer"));
    }
}
