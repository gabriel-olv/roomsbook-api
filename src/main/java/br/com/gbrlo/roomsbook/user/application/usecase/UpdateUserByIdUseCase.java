package br.com.gbrlo.roomsbook.user.application.usecase;

import br.com.gbrlo.roomsbook.common.domain.service.PassEncoder;
import br.com.gbrlo.roomsbook.user.application.model.UserUpdate;
import br.com.gbrlo.roomsbook.user.domain.exception.UserNotFoundException;
import br.com.gbrlo.roomsbook.user.domain.model.User;
import br.com.gbrlo.roomsbook.user.domain.repository.UserRepository;

import java.util.Objects;

public class UpdateUserByIdUseCase {

    private final UserRepository userRepository;
    private final PassEncoder passEncoder;

    public UpdateUserByIdUseCase(UserRepository userRepository,
                                 PassEncoder passEncoder) {
        this.userRepository = userRepository;
        this.passEncoder = passEncoder;
    }

    public void execute(Long userId, UserUpdate userUpdate) {
        User user = userRepository.findBy(userId)
                .orElseThrow(() -> new UserNotFoundException("User not found with id " + userId + "."));

        user.changeName(userUpdate.name());
        user.changeEmail(userUpdate.email());
        if (userUpdate.password() != null) {
            var rawPass = userUpdate.password();
            user.changePassword(passEncoder.encode(rawPass));
        }
        userRepository.save(user);
    }
}
