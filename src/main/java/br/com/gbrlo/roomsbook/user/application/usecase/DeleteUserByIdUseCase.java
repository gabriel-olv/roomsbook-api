package br.com.gbrlo.roomsbook.user.application.usecase;

import br.com.gbrlo.roomsbook.user.domain.repository.UserRepository;

public class DeleteUserByIdUseCase {

    private final UserRepository userRepository;

    public DeleteUserByIdUseCase(UserRepository userRepository) {
        this.userRepository = userRepository;
    }

    public void execute(Long id) {
        userRepository.delete(id);
    }
}
