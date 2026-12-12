package br.com.gbrlo.roomsbook.user.infrastructure.transaction;

import br.com.gbrlo.roomsbook.common.domain.service.PassEncoder;
import br.com.gbrlo.roomsbook.user.application.model.UserNew;
import br.com.gbrlo.roomsbook.user.application.model.UserSummary;
import br.com.gbrlo.roomsbook.user.application.usecase.CreateUserUseCase;
import br.com.gbrlo.roomsbook.user.domain.repository.UserRepository;
import org.springframework.stereotype.Component;
import org.springframework.transaction.annotation.Transactional;

@Component
public class TransactionalCreateUser extends CreateUserUseCase {

    public TransactionalCreateUser(UserRepository userRepository, PassEncoder passEncoder) {
        super(userRepository, passEncoder);
    }

    @Override
    @Transactional
    public UserSummary execute(UserNew userNew) {
        return super.execute(userNew);
    }
}
