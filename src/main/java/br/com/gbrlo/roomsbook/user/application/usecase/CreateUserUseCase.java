package br.com.gbrlo.roomsbook.user.application.usecase;

import br.com.gbrlo.roomsbook.common.domain.service.PassEncoder;
import br.com.gbrlo.roomsbook.user.application.model.UserNew;
import br.com.gbrlo.roomsbook.user.application.model.UserSummary;
import br.com.gbrlo.roomsbook.user.domain.model.User;
import br.com.gbrlo.roomsbook.user.domain.repository.UserRepository;

public class CreateUserUseCase {

    private final UserRepository userRepository;
    private final PassEncoder passEncoder;

    public CreateUserUseCase(UserRepository userRepository, PassEncoder passEncoder) {
        this.userRepository = userRepository;
        this.passEncoder = passEncoder;
    }

    public UserSummary execute(UserNew userNew) {
        User user = userNew.toUser();

        var rawPass = user.getPassword();
        user.changePassword(passEncoder.encode(rawPass));

        user = userRepository.save(user);
        return UserSummary.from(user);
    }
}
