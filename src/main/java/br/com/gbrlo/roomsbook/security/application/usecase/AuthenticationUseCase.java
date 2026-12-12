package br.com.gbrlo.roomsbook.security.application.usecase;

import br.com.gbrlo.roomsbook.common.domain.service.PassEncoder;
import br.com.gbrlo.roomsbook.security.domain.exception.InvalidCredentialsException;
import br.com.gbrlo.roomsbook.security.domain.model.AuthenticationUser;
import br.com.gbrlo.roomsbook.security.domain.repository.AuthenticationCredentialRepository;

public class AuthenticationUseCase {

    private final AuthenticationCredentialRepository authenticationCredentialRepository;
    private final PassEncoder passEncoder;

    public AuthenticationUseCase(AuthenticationCredentialRepository authenticationCredentialRepository,
                                 PassEncoder passEncoder) {
        this.authenticationCredentialRepository = authenticationCredentialRepository;
        this.passEncoder = passEncoder;
    }

    public AuthenticationUser execute(String email, String rawPassword) {
        var authCredentials = authenticationCredentialRepository.findByEmail(email)
                .orElseThrow(() -> new InvalidCredentialsException());

        var passwordMatches = passEncoder.matches(rawPassword, authCredentials.getPassword());

        if (!passwordMatches) {
            throw new InvalidCredentialsException();
        }

        return authCredentials;
    }
}
