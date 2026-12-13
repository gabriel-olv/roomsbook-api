package br.com.gbrlo.roomsbook.security.application.usecase;

import br.com.gbrlo.roomsbook.common.domain.service.PassEncoder;
import br.com.gbrlo.roomsbook.security.domain.exception.InvalidCredentialsException;
import br.com.gbrlo.roomsbook.security.domain.model.AuthenticationUser;
import br.com.gbrlo.roomsbook.security.domain.repository.AuthenticationUserRepository;

public class AuthenticationUseCase {

    private final AuthenticationUserRepository authenticationUserRepository;
    private final PassEncoder passEncoder;

    public AuthenticationUseCase(AuthenticationUserRepository authenticationUserRepository,
                                 PassEncoder passEncoder) {
        this.authenticationUserRepository = authenticationUserRepository;
        this.passEncoder = passEncoder;
    }

    public AuthenticationUser execute(String email, String rawPassword) {
        var authCredentials = authenticationUserRepository.findByEmail(email)
                .orElseThrow(() -> new InvalidCredentialsException());

        var passwordMatches = passEncoder.matches(rawPassword, authCredentials.getPassword());

        if (!passwordMatches) {
            throw new InvalidCredentialsException();
        }

        return authCredentials;
    }
}
