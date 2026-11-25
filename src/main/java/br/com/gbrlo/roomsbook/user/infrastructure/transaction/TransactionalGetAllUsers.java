package br.com.gbrlo.roomsbook.user.infrastructure.transaction;

import br.com.gbrlo.roomsbook.common.domain.pagination.PageParam;
import br.com.gbrlo.roomsbook.common.domain.pagination.PageResult;
import br.com.gbrlo.roomsbook.user.application.model.UserSummary;
import br.com.gbrlo.roomsbook.user.application.usecase.GetAllUsersUseCase;
import br.com.gbrlo.roomsbook.user.domain.repository.UserRepository;
import org.springframework.stereotype.Component;
import org.springframework.transaction.annotation.Transactional;

@Component
public class TransactionalGetAllUsers extends GetAllUsersUseCase {

    public TransactionalGetAllUsers(UserRepository userRepository) {
        super(userRepository);
    }

    @Override
    @Transactional(readOnly = true)
    public PageResult<UserSummary> execute(PageParam pageParam) {
        return super.execute(pageParam);
    }
}
