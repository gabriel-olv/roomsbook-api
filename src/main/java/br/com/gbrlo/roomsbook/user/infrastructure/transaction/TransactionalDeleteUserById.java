package br.com.gbrlo.roomsbook.user.infrastructure.transaction;

import br.com.gbrlo.roomsbook.user.application.usecase.DeleteUserByIdUseCase;
import br.com.gbrlo.roomsbook.user.domain.repository.UserRepository;
import org.springframework.stereotype.Component;
import org.springframework.transaction.annotation.Transactional;

@Component
public class TransactionalDeleteUserById extends DeleteUserByIdUseCase {

    public TransactionalDeleteUserById(UserRepository userRepository) {
        super(userRepository);
    }

    @Override
    @Transactional
    public void execute(Long id) {
        super.execute(id);
    }
}
