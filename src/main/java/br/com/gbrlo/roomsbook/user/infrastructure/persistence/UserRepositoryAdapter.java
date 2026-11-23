package br.com.gbrlo.roomsbook.user.infrastructure.persistence;

import br.com.gbrlo.roomsbook.common.domain.pagination.PageParam;
import br.com.gbrlo.roomsbook.common.domain.pagination.PageParamDirection;
import br.com.gbrlo.roomsbook.common.domain.pagination.PageParamOrder;
import br.com.gbrlo.roomsbook.common.domain.pagination.PageResult;
import br.com.gbrlo.roomsbook.user.domain.model.User;
import br.com.gbrlo.roomsbook.user.domain.repository.UserRepository;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public class UserRepositoryAdapter implements UserRepository {

    private final UserJpaRepository userJpaRepository;

    public UserRepositoryAdapter(UserJpaRepository userJpaRepository) {
        this.userJpaRepository = userJpaRepository;
    }

    @Override
    public User save(User user) {
        var entity = userJpaRepository.save(toEntity(user));
        return toUser(entity);
    }

    @Override
    public Optional<User> findBy(Long userId) {
        var entity = userJpaRepository.findById(userId);
        return entity.map(this::toUser);
    }

    @Override
    public void delete(Long userId) {
        userJpaRepository.deleteById(userId);
    }

    @Override
    public PageResult<User> findAll(PageParam pageParam) {
        Sort.Direction direction = getSortDirection(pageParam.order());
        Pageable pageable = PageRequest.of(pageParam.page(), pageParam.size(), direction, pageParam.order().field());

        Page<UserJpaEntity> entityPage = userJpaRepository.findAll(pageable);

        return pageResultOf(entityPage);
    }

    private Sort.Direction getSortDirection(PageParamOrder order) {
        return order.direction().equals(PageParamDirection.ASCENDING) ? Sort.Direction.ASC : Sort.Direction.DESC;
    }

    private PageResult pageResultOf(Page<UserJpaEntity> page) {
        List<User> content = page.getContent().stream().map(this::toUser).toList();
        long totalElements = page.getTotalElements();
        int totalPages = page.getTotalPages();
        int elements = page.getNumberOfElements();
        int number = page.getNumber();

        return new PageResult(number, elements, totalElements, totalPages, content);
    }

    private UserJpaEntity toEntity(User user) {
        return new UserJpaEntity(user.getId(), user.getName());
    }

    private User toUser(UserJpaEntity userJpaEntity) {
        return new User(userJpaEntity.getId(), userJpaEntity.getName());
    }
}
