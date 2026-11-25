package br.com.gbrlo.roomsbook.user.application.usecase;

import br.com.gbrlo.roomsbook.config.TestcontainersConfig;
import br.com.gbrlo.roomsbook.user.application.model.UserSummary;
import br.com.gbrlo.roomsbook.user.domain.exception.UserNotFoundException;
import br.com.gbrlo.roomsbook.user.domain.model.User;
import br.com.gbrlo.roomsbook.user.domain.repository.UserRepository;
import br.com.gbrlo.roomsbook.user.infrastructure.persistence.UserRepositoryAdapter;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.context.annotation.Import;

import static org.assertj.core.api.Assertions.assertThatThrownBy;
import static org.junit.jupiter.api.Assertions.*;

@SpringBootTest
@Import({
        TestcontainersConfig.class,
        UserRepositoryAdapter.class
})
class GetUserByIdUseCaseTest {

    @Autowired
    private UserRepository userRepository;

    @Autowired
    private GetUserByIdUseCase getUserByIdUseCase;

    private Long userId;

    @BeforeEach
    void setUp() {
        userId = userRepository.save(new User(null, "Daiana Jolie")).getId();
    }

    @Test
    void shouldGetUserById() {
        var userSummary = getUserByIdUseCase.execute(userId);

        assertNotNull(userSummary);
        assertEquals("Daiana Jolie", userSummary.name());
    }

    @Test
    void shouldThrowIfUserDoesNotExist() {
        assertThatThrownBy(() -> getUserByIdUseCase.execute(99L))
                .isInstanceOf(UserNotFoundException.class)
                .message().isEqualTo("User not found with id " + 99 + ".");
    }
}