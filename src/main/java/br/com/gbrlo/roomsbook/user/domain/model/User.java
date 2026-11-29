package br.com.gbrlo.roomsbook.user.domain.model;

import java.util.Objects;

/**
 * Representa o usuário que realiza reservas com "id" e "nome".
 */
public class User {

    private Long id;
    private String name;

    public User(Long id, String name) {
        this.id = id;
        this.name = name;
    }

    public void changeName(String name) {
        if (name == null || name.isBlank()) return;
        this.name = name;
    }

    public String getName() {
        return name;
    }

    public Long getId() {
        return id;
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
