package br.com.gbrlo.roomsbook.user.infrastructure.transaction;

import br.com.gbrlo.roomsbook.user.application.model.UserNew;
import br.com.gbrlo.roomsbook.user.application.model.UserSummary;
import br.com.gbrlo.roomsbook.user.application.usecase.CreateUserUseCase;
import br.com.gbrlo.roomsbook.user.domain.repository.UserRepository;
import org.springframework.stereotype.Component;
import org.springframework.transaction.annotation.Transactional;

@Component
public class TransactionalCreateUser extends CreateUserUseCase {

    public TransactionalCreateUser(UserRepository userRepository) {
        super(userRepository);
    }

    @Override
    @Transactional
    public UserSummary execute(UserNew userNew) {
        return super.execute(userNew);
    }
}
