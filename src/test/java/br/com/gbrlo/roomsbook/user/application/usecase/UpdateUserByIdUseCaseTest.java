package br.com.gbrlo.roomsbook.user.application.usecase;

import br.com.gbrlo.roomsbook.config.TestcontainersConfig;
import br.com.gbrlo.roomsbook.user.application.model.UserUpdate;
import br.com.gbrlo.roomsbook.user.domain.model.User;
import br.com.gbrlo.roomsbook.user.domain.repository.UserRepository;
import br.com.gbrlo.roomsbook.user.infrastructure.persistence.UserRepositoryAdapter;
import br.com.gbrlo.roomsbook.user.infrastructure.transaction.TransactionalUpdateUser;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.context.annotation.Import;

import static org.junit.jupiter.api.Assertions.*;

@SpringBootTest
@Import({TestcontainersConfig.class, UserRepositoryAdapter.class})
class UpdateUserByIdUseCaseTest {

    @Autowired
    private UserRepository userRepository;

    @Autowired
    private UpdateUserByIdUseCase updateUserByIdUseCase;

    private Long userId;

    @BeforeEach
    void setUp() {
        userId = userRepository.save(new User(null, "Mary White", "mary.w@email.com", "mary123")).getId();
    }

    @Test
    void shouldUseTransactionalImplementation() {
        assertInstanceOf(TransactionalUpdateUser.class, updateUserByIdUseCase);
    }

    @Test
    void shouldUpdateUser() {
        updateUserByIdUseCase.execute(userId, new UserUpdate("Mary Black", "mary@email.com", "mary123"));

        var retrieved = userRepository.findBy(userId).orElse(null);

        assertNotNull(retrieved);
        assertEquals("Mary Black", retrieved.getName());
    }

//    @Test
//    void shouldRollbackWhenExceptionOccurs() {
//        assertThrows(RuntimeException.class, () ->
//                updateUserByIdUseCase.execute(userId, new UserUpdate("Mary Black")));
//
//        var retrieved = userRepository.findBy(userId).orElse(null);
//
//        assertNotNull(retrieved);
//        assertEquals("Mary White", retrieved.getName());
//    }
}