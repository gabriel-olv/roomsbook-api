package br.com.gbrlo.roomsbook.user.application.usecase;

import br.com.gbrlo.roomsbook.user.application.model.UserUpdate;
import br.com.gbrlo.roomsbook.user.domain.exception.UserNotFoundException;
import br.com.gbrlo.roomsbook.user.domain.model.User;
import br.com.gbrlo.roomsbook.user.domain.repository.UserRepository;

public class UpdateUserByIdUseCase {

    private final UserRepository userRepository;

    public UpdateUserByIdUseCase(UserRepository userRepository) {
        this.userRepository = userRepository;
    }

    public void execute(Long userId, UserUpdate userUpdate) {
        User user = userRepository.findBy(userId)
                .orElseThrow(() -> new UserNotFoundException("User not found with id " + userId + "."));

        user.changeName(userUpdate.name());
        userRepository.save(user);
    }
}
