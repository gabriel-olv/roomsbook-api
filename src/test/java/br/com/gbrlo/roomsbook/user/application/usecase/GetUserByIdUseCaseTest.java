package br.com.gbrlo.roomsbook.user.application.usecase;

import br.com.gbrlo.roomsbook.user.domain.exception.UserNotFoundException;
import br.com.gbrlo.roomsbook.user.domain.model.User;
import br.com.gbrlo.roomsbook.user.domain.repository.UserRepository;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.Mockito;
import org.mockito.junit.jupiter.MockitoExtension;

import java.util.Optional;

import static org.assertj.core.api.Assertions.assertThatThrownBy;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.mockito.ArgumentMatchers.any;

@ExtendWith(MockitoExtension.class)
class GetUserByIdUseCaseTest {

    @Mock
    private UserRepository userRepository;

    @InjectMocks
    private GetUserByIdUseCase getUserByIdUseCase;

    @Test
    void shouldGetUserById() {
        Mockito.when(userRepository.findBy(any(Long.class)))
                .thenReturn(Optional.of(new User(1L, "Daiana Jolie", "daiana@email.com", "daiana123")));

        var userSummary = getUserByIdUseCase.execute(1L);

        assertNotNull(userSummary);
        assertEquals("Daiana Jolie", userSummary.name());
    }

    @Test
    void shouldThrowIfUserDoesNotExist() {
        Mockito.when(userRepository.findBy(any(Long.class)))
                .thenThrow(new UserNotFoundException("User not found with id 99."));

        assertThatThrownBy(() -> getUserByIdUseCase.execute(99L))
                .isInstanceOf(UserNotFoundException.class)
                .message().isEqualTo("User not found with id 99.");
    }
}