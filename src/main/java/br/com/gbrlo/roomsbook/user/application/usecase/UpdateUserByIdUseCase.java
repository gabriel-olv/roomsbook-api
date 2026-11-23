package br.com.gbrlo.roomsbook.user.application.usecase;

import br.com.gbrlo.roomsbook.user.application.model.UserUpdate;

public interface UpdateUserByIdUseCase {
    void execute(Long userId, UserUpdate userUpdate);
}
