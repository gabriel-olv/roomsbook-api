package br.com.gbrlo.roomsbook.user.application.usecase;

import br.com.gbrlo.roomsbook.user.application.model.UserNew;
import br.com.gbrlo.roomsbook.user.application.model.UserSummary;

public interface DeleteUserByIdUseCase {
    void execute(Long id);
}
