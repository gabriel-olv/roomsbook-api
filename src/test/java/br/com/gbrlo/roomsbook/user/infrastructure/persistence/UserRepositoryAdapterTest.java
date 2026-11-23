package br.com.gbrlo.roomsbook.user.infrastructure.persistence;

import br.com.gbrlo.roomsbook.user.domain.model.User;
import br.com.gbrlo.roomsbook.user.domain.repository.UserRepository;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.data.jpa.test.autoconfigure.DataJpaTest;
import org.springframework.boot.jdbc.test.autoconfigure.AutoConfigureTestDatabase;
import org.springframework.context.annotation.Import;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotNull;

@DataJpaTest
@Import({TestcontainersConfig.class, UserRepositoryAdapter.class})
@AutoConfigureTestDatabase(
        replace = AutoConfigureTestDatabase.Replace.NONE
)
class UserRepositoryAdapterTest {

    @Autowired
    private UserRepository userRepository;

    @Test
    void shouldSaveAUser() {
        var userToSave = new User(null, "Joseph Blue");

        var savedUser = userRepository.save(userToSave);

        assertNotNull(savedUser);
        assertNotNull(savedUser.getId());
        assertEquals("Joseph Blue", savedUser.getName());
    }

    @Test
    void shouldFindAUser() {
        var userToSave = new User(null, "Joseph Blue");
        var savedUser = userRepository.save(userToSave);
        var userIdToFind = savedUser.getId();

        var foundUser = userRepository.findBy(userIdToFind).orElse(null);

        assertNotNull(foundUser);
        assertEquals("Joseph Blue", savedUser.getName());
    }
}