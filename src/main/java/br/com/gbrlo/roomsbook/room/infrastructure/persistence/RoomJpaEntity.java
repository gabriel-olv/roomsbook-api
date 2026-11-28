package br.com.gbrlo.roomsbook.room.infrastructure.persistence;

import jakarta.persistence.*;

@Entity
@Table(name = "tb_rooms")
public class RoomJpaEntity {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(length = 50, nullable = false, unique = true)
    private String name;

    @Column(nullable = false)
    private Integer number;

    @Column(nullable = false)
    private Integer capacity;

    @Column(nullable = false)
    private Boolean active;

    public RoomJpaEntity() {
    }

    public RoomJpaEntity(Long id, String name, Integer number, Integer capacity, Boolean active) {
        this.id = id;
        this.name = name;
        this.number = number;
        this.capacity = capacity;
        this.active = active;
    }

    public Long getId() {
        return id;
    }

    public String getName() {
        return name;
    }

    public Integer getNumber() {
        return number;
    }

    public Integer getCapacity() {
        return capacity;
    }

    public Boolean isActive() {
        return active;
    }
}
