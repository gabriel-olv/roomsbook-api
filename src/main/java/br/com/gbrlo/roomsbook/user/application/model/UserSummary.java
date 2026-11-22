package br.com.gbrlo.roomsbook.user.application.model;

import br.com.gbrlo.roomsbook.user.domain.model.User;

public record UserSummary(Long id, String name) {
    public static UserSummary from(User user) {
        return new UserSummary(user.getId(), user.getName());
    }
}
