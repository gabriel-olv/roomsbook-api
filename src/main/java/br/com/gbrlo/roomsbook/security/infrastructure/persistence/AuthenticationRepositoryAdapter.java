package br.com.gbrlo.roomsbook.security.infrastructure.persistence;

import br.com.gbrlo.roomsbook.security.domain.model.AuthenticationUser;
import br.com.gbrlo.roomsbook.security.domain.repository.AuthenticationCredentialRepository;
import br.com.gbrlo.roomsbook.user.infrastructure.persistence.UserJpaEntity;
import br.com.gbrlo.roomsbook.user.infrastructure.persistence.UserJpaRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
public class AuthenticationRepositoryAdapter implements AuthenticationCredentialRepository {

    private final UserJpaRepository userJpaRepository;

    public AuthenticationRepositoryAdapter(UserJpaRepository userJpaRepository) {
        this.userJpaRepository = userJpaRepository;
    }

    @Override
    public Optional<AuthenticationUser> findByEmail(String email) {
        return userJpaRepository.findByEmail(email).map(this::fromUserJpaEntity);
    }

    private AuthenticationUser fromUserJpaEntity(UserJpaEntity userJpaEntity) {
        return new AuthenticationUser(userJpaEntity.getId(), userJpaEntity.getEmail(), userJpaEntity.getPassword());
    }
}
