package br.com.gbrlo.roomsbook.user.application.usecase;

import br.com.gbrlo.roomsbook.user.application.model.UserSummary;

public interface GetUserByIdUseCase {
    UserSummary execute(Long userId);
}
