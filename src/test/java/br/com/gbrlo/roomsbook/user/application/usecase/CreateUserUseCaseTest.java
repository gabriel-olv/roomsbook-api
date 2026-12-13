package br.com.gbrlo.roomsbook.user.application.usecase;

import br.com.gbrlo.roomsbook.common.domain.service.PassEncoder;
import br.com.gbrlo.roomsbook.user.application.model.UserNew;
import br.com.gbrlo.roomsbook.user.domain.model.User;
import br.com.gbrlo.roomsbook.user.domain.repository.UserRepository;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.Mockito;
import org.mockito.junit.jupiter.MockitoExtension;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.mockito.ArgumentMatchers.any;

@ExtendWith(MockitoExtension.class)
class CreateUserUseCaseTest {

    @Mock
    private UserRepository userRepository;

    @Mock
    private PassEncoder passEncoder;

    @InjectMocks
    private CreateUserUseCase createUserUseCase;

    @Test
    void shouldCreateUser() {
        var userNew = new UserNew("John Doe", "john@email.com", "john123");
        Mockito.when(userRepository.save(any(User.class))).thenReturn(new User(1L, "John Doe", "john@email.com", any(String.class)));

        var userSummary = createUserUseCase.execute(userNew);

        assertNotNull(userSummary);
        assertEquals("John Doe", userSummary.name());

        Mockito.verify(userRepository).save(any(User.class));
        Mockito.verify(passEncoder).encode(any(String.class));
    }
}