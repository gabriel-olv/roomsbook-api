package br.com.gbrlo.roomsbook.user.application.usecase;

import br.com.gbrlo.roomsbook.user.application.model.UserSummary;
import br.com.gbrlo.roomsbook.user.domain.exception.UserNotFoundException;
import br.com.gbrlo.roomsbook.user.domain.repository.UserRepository;

public class GetUserByIdUseCase {

    private final UserRepository userRepository;

    public GetUserByIdUseCase(UserRepository userRepository) {
        this.userRepository = userRepository;
    }

    public UserSummary execute(Long userId) {
        var user = userRepository.findBy(userId)
                .orElseThrow(() -> new UserNotFoundException("User not found with id " + userId + "."));
        return UserSummary.from(user);
    }
}
