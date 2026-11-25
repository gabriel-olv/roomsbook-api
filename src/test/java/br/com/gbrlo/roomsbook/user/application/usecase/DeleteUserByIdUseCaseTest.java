package br.com.gbrlo.roomsbook.user.application.usecase;

import br.com.gbrlo.roomsbook.user.domain.repository.UserRepository;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.util.Random;

import static org.mockito.Mockito.verify;

@ExtendWith(MockitoExtension.class)
class DeleteUserByIdUseCaseTest {

    @Mock
    private UserRepository userRepository;

    @InjectMocks
    private DeleteUserByIdUseCase deleteUserByIdUseCase;

    @Test
    void shouldDeleteAUser() {
        Long id = new Random().nextLong();
        deleteUserByIdUseCase.execute(id);
        verify(userRepository).delete(id);
    }
}