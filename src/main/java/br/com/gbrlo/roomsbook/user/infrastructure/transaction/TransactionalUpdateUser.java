package br.com.gbrlo.roomsbook.user.infrastructure.transaction;

import br.com.gbrlo.roomsbook.common.domain.service.PassEncoder;
import br.com.gbrlo.roomsbook.user.application.model.UserUpdate;
import br.com.gbrlo.roomsbook.user.application.usecase.UpdateUserByIdUseCase;
import br.com.gbrlo.roomsbook.user.domain.repository.UserRepository;
import org.springframework.stereotype.Component;
import org.springframework.transaction.annotation.Transactional;

@Component
public class TransactionalUpdateUser extends UpdateUserByIdUseCase {

    public TransactionalUpdateUser(UserRepository userRepository, PassEncoder passEncoder) {
        super(userRepository, passEncoder);
    }

    @Override
    @Transactional
    public void execute(Long userId, UserUpdate userUpdate) {
        super.execute(userId, userUpdate);
    }
}
