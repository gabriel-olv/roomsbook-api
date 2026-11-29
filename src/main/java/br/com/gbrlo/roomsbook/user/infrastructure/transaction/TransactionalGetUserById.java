package br.com.gbrlo.roomsbook.user.infrastructure.transaction;

import br.com.gbrlo.roomsbook.user.application.model.UserSummary;
import br.com.gbrlo.roomsbook.user.application.usecase.GetUserByIdUseCase;
import br.com.gbrlo.roomsbook.user.domain.repository.UserRepository;
import org.springframework.stereotype.Component;
import org.springframework.transaction.annotation.Transactional;

@Component
public class TransactionalGetUserById extends GetUserByIdUseCase {

    public TransactionalGetUserById(UserRepository userRepository) {
        super(userRepository);
    }

    @Override
    @Transactional(readOnly = true)
    public UserSummary execute(Long userId) {
        return super.execute(userId);
    }
}
