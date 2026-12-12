package br.com.gbrlo.roomsbook.security.domain.repository;

import br.com.gbrlo.roomsbook.security.domain.model.AuthenticationUser;

import java.util.Optional;

public interface AuthenticationCredentialRepository {

    Optional<AuthenticationUser> findByEmail(String email);
}
