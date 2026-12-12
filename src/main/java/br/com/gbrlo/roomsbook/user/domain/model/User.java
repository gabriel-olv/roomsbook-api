package br.com.gbrlo.roomsbook.user.domain.model;

import java.util.Objects;

/**
 * Representa o usuário que realiza reservas.
 */
public class User {

    private Long id;
    private String name;
    private String email;
    private String password;

    public User(Long id, String name, String email, String password) {
        this.id = id;
        this.name = name;
        this.email = email;
        this.password = password;
    }

    public void changeName(String name) {
        if (name == null || name.isBlank()) return;
        this.name = name;
    }

    public void changeEmail(String email) {
        if (email == null || email.isBlank()) return;
        this.email = email;
    }

    public void changePassword(String password) {
        if (password == null || password.isBlank()) return;
        this.password = password;
    }

    public String getName() {
        return name;
    }

    public Long getId() {
        return id;
    }

    public String getEmail() {
        return email;
    }

    public String getPassword() {
        return password;
    }

    @Override
    public boolean equals(Object o) {
        if (!(o instanceof User user)) return false;
        return Objects.equals(id, user.id);
    }

    @Override
    public int hashCode() {
        return Objects.hashCode(id);
    }
}
