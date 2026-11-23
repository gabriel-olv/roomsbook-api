package br.com.gbrlo.roomsbook.user.application.usecase;

import br.com.gbrlo.roomsbook.common.domain.pagination.PageParam;
import br.com.gbrlo.roomsbook.common.domain.pagination.PageResult;
import br.com.gbrlo.roomsbook.user.application.model.UserSummary;

public interface GetAllUsersUseCase {
    PageResult<UserSummary> execute(PageParam pageParam);
}
