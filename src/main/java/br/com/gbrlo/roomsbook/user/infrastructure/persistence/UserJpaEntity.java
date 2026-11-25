package br.com.gbrlo.roomsbook.user.infrastructure.persistence;

import jakarta.persistence.*;

@Entity
@Table(name = "tb_users")
public class UserJpaEntity {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(length = 100, nullable = false)
    private String name;

    public UserJpaEntity() {
    }

    public UserJpaEntity(Long id, String name) {
        this.id = id;
        this.name = name;
    }

    public String getName() {
        return name;
    }

    public Long getId() {
        return id;
    }
}
