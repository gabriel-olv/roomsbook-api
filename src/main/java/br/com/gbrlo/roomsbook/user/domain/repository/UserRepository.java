package br.com.gbrlo.roomsbook.user.domain.repository;

import br.com.gbrlo.roomsbook.user.domain.model.User;

import java.util.Optional;

public interface UserRepository {

    Optional<User> findBy(Long userId);
}
