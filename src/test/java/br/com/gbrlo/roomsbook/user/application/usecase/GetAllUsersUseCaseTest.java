package br.com.gbrlo.roomsbook.user.application.usecase;

import br.com.gbrlo.roomsbook.common.domain.pagination.PageParam;
import br.com.gbrlo.roomsbook.common.domain.pagination.PageParamOrder;
import br.com.gbrlo.roomsbook.common.domain.pagination.PageResult;
import br.com.gbrlo.roomsbook.user.application.model.UserSummary;
import br.com.gbrlo.roomsbook.user.domain.model.User;
import br.com.gbrlo.roomsbook.user.domain.repository.UserRepository;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;

import static org.assertj.core.api.Assertions.assertThat;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.when;

@ExtendWith(MockitoExtension.class)
class GetAllUsersUseCaseTest {

    @Mock
    private UserRepository userRepository;

    @InjectMocks
    private GetAllUsersUseCase getAllUsersUseCase;

    @Test
    void shouldGetAllUsers() {
        var users = new ArrayList<>(List.of(
                new User(4L, "Jennifer Chita", "jennifer@email.com", "jennifer123"),
                new User(2L, "John Doe", "john@email.com", "john123"),
                new User(3L, "Marcus Morrow", "marcus@email.com", "marcus123"),
                new User(1L, "Oliver Patrick", "oliver@email.com", "oliver123")));
        users.sort(Comparator.comparing(User::getId));
        when(userRepository.findAll(any(PageParam.class)))
                .thenReturn(new PageResult<>(0, 2, 4L, 2, users));

        var summaryPage = getAllUsersUseCase.execute(new PageParam(0, 2, PageParamOrder.ascendingByField("id")));

        assertNotNull(summaryPage);
        assertThat(summaryPage.content())
                .isNotNull()
                .extracting(UserSummary::name)
                .containsExactly("Oliver Patrick", "John Doe", "Marcus Morrow", "Jennifer Chita");
    }
}