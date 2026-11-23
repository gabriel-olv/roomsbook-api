package br.com.gbrlo.roomsbook.user.infrastructure.persistence;

import br.com.gbrlo.roomsbook.user.domain.model.User;
import br.com.gbrlo.roomsbook.user.domain.repository.UserRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
public class UserRepositoryAdapter implements UserRepository {

    private UserJpaRepository userJpaRepository;

    public UserRepositoryAdapter(UserJpaRepository userJpaRepository) {
        this.userJpaRepository = userJpaRepository;
    }

    @Override
    public User save(User user) {
        var entity = userJpaRepository.save(toEntity(user));
        return toUser(entity);
    }

    @Override
    public Optional<User> findBy(Long userId) {
        var entity = userJpaRepository.findById(userId);
        return entity.map(this::toUser);
    }

    private UserJpaEntity toEntity(User user) {
        return new UserJpaEntity(user.getId(), user.getName());
    }

    private User toUser(UserJpaEntity userJpaEntity) {
        return new User(userJpaEntity.getId(), userJpaEntity.getName());
    }
}
