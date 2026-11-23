package br.com.gbrlo.roomsbook.user.domain.repository;

import br.com.gbrlo.roomsbook.common.domain.pagination.PageParam;
import br.com.gbrlo.roomsbook.common.domain.pagination.PageResult;
import br.com.gbrlo.roomsbook.user.domain.model.User;

import java.util.Optional;

public interface UserRepository {

    User save(User user);

    Optional<User> findBy(Long userId);

    PageResult<User> findAll(PageParam pageParam);

    void delete(Long userId);
}
