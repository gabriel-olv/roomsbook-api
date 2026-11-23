package br.com.gbrlo.roomsbook.user.domain.repository;

import br.com.gbrlo.roomsbook.user.domain.model.User;

import java.util.Optional;

public interface UserRepository {

    User save(User user);

    Optional<User> findBy(Long userId);
}
