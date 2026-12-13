package br.com.gbrlo.roomsbook.user.application.model;

import br.com.gbrlo.roomsbook.user.domain.model.User;
import jakarta.validation.constraints.Email;
import org.hibernate.validator.constraints.Length;

public record UserUpdate(
        @Length(max = 100, message = "Name has max length = {max}")
        String name,

        @Length(max = 100, message = "Email has max length = {max}")
        @Email(message = "Email is invalid")
        String email,

        @Length(max = 20, message = "Password has max length = {max}")
        String password) {

    public User toUser() {
        return new User(null, name, email, password);
    }
}
