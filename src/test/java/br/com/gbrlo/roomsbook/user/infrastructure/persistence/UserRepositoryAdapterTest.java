package br.com.gbrlo.roomsbook.user.infrastructure.persistence;

import br.com.gbrlo.roomsbook.common.domain.pagination.PageParam;
import br.com.gbrlo.roomsbook.common.domain.pagination.PageParamOrder;
import br.com.gbrlo.roomsbook.config.TestcontainersConfig;
import br.com.gbrlo.roomsbook.user.domain.model.User;
import br.com.gbrlo.roomsbook.user.domain.repository.UserRepository;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.data.jpa.test.autoconfigure.DataJpaTest;
import org.springframework.boot.jdbc.test.autoconfigure.AutoConfigureTestDatabase;
import org.springframework.context.annotation.Import;

import java.util.Arrays;

import static org.assertj.core.api.Assertions.assertThat;
import static org.junit.jupiter.api.Assertions.*;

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
        var userToSave = new User(null, "Joseph Blue", "joseph@email.com", "joseph123");

        var savedUser = userRepository.save(userToSave);

        assertNotNull(savedUser);
        assertNotNull(savedUser.getId());
        assertEquals("Joseph Blue", savedUser.getName());
    }

    @Test
    void shouldFindAUser() {
        var userToSave = new User(null, "Joseph Blue", "joseph@email.com", "joseph123");
        var savedUser = userRepository.save(userToSave);
        var userIdToFind = savedUser.getId();

        var foundUser = userRepository.findBy(userIdToFind).orElse(null);

        assertNotNull(foundUser);
        assertEquals("Joseph Blue", savedUser.getName());
    }

    @Test
    void shouldDeleteAUser() {
        var userToSave = new User(null, "Joseph Blue", "joseph@email.com", "joseph123");
        var savedUser = userRepository.save(userToSave);
        var userIdToDelete = savedUser.getId();

        userRepository.delete(userIdToDelete);

        var foundUser = userRepository.findBy(userIdToDelete).orElse(null);

        assertNull(foundUser);
    }

    @Test
    void shouldFindAllPaginated() {
        var pageParam = new PageParam(0, 2, PageParamOrder.descendingByField("name"));
        var user1 = new User(null, "Joseph Blue", "joseph@email.com", "joseph123");
        var user2 = new User(null, "Mark Ching", "mark@email.com", "mark123");
        var user3 = new User(null, "John Doe", "john@email.com", "john123");
        var user4 = new User(null, "Loren White", "loren@email.com", "loren123");
        saveAll(user1, user2, user3, user4);

        var pageResult = userRepository.findAll(pageParam);

        assertEquals(0, pageResult.page());
        assertEquals(2, pageResult.size());
        assertEquals(4, pageResult.totalElements());
        assertEquals(2, pageResult.totalPages());
        assertThat(pageResult.content())
                .extracting(User::getName)
                .containsExactly("Mark Ching", "Loren White");
    }

    private void saveAll(User... users) {
        Arrays.stream(users).forEach(userRepository::save);
    }
}