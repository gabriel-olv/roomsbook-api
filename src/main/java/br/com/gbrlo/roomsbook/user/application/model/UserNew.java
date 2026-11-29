package br.com.gbrlo.roomsbook.user.application.model;

import br.com.gbrlo.roomsbook.user.domain.model.User;
import jakarta.validation.constraints.NotBlank;
import org.hibernate.validator.constraints.Length;

public record UserNew(
        @NotBlank(message = "Name is required")
        @Length(max = 100, message = "Name has max length = {max}")
        String name) {
    public User toUser() {
        return new User(null, name);
    }
}
