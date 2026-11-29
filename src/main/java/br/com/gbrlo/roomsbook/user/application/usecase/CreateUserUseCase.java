package br.com.gbrlo.roomsbook.user.application.usecase;

import br.com.gbrlo.roomsbook.user.application.model.UserNew;
import br.com.gbrlo.roomsbook.user.application.model.UserSummary;
import br.com.gbrlo.roomsbook.user.domain.model.User;
import br.com.gbrlo.roomsbook.user.domain.repository.UserRepository;

public class CreateUserUseCase {

    private final UserRepository userRepository;

    public CreateUserUseCase(UserRepository userRepository) {
        this.userRepository = userRepository;
    }

    public UserSummary execute(UserNew userNew) {
        User user = userNew.toUser();
        user = userRepository.save(user);
        return UserSummary.from(user);
    }
}
