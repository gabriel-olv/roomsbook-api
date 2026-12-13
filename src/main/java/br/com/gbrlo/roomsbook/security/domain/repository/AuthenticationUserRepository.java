package br.com.gbrlo.roomsbook.security.domain.repository;

import br.com.gbrlo.roomsbook.security.domain.model.AuthenticationUser;

import java.util.Optional;

public interface AuthenticationUserRepository {

    Optional<AuthenticationUser> findByEmail(String email);
}
