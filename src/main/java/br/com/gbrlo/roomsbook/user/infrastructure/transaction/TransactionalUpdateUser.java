package br.com.gbrlo.roomsbook.user.infrastructure.transaction;

import br.com.gbrlo.roomsbook.user.application.model.UserUpdate;
import br.com.gbrlo.roomsbook.user.application.usecase.UpdateUserByIdUseCase;
import br.com.gbrlo.roomsbook.user.domain.repository.UserRepository;
import org.springframework.stereotype.Component;
import org.springframework.transaction.annotation.Transactional;

@Component
public class TransactionalUpdateUser extends UpdateUserByIdUseCase {

    public TransactionalUpdateUser(UserRepository userRepository) {
        super(userRepository);
    }

    @Override
    @Transactional
    public void execute(Long userId, UserUpdate userUpdate) {
        super.execute(userId, userUpdate);
    }
}
