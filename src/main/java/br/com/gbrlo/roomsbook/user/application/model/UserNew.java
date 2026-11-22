package br.com.gbrlo.roomsbook.user.application.model;

import br.com.gbrlo.roomsbook.user.domain.model.User;

public record UserNew(String name) {
    public User toUser() {
        return new User(null, name);
    }
}
