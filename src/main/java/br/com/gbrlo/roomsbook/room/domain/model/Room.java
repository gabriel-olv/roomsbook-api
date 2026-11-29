package br.com.gbrlo.roomsbook.room.domain.model;

import br.com.gbrlo.roomsbook.room.domain.exception.RoomCapacityException;

import java.util.Objects;

public class Room {

    private Long id;
    private String name;
    private Integer number;
    private Integer capacity;
    private Boolean active;

    public Room(Long id, String name, Integer number, Integer capacity) {
        if (capacity <= 0) {
            throw new RoomCapacityException("Room capacity must be positive.");
        }
        this.id = id;
        this.name = name;
        this.number = number;
        this.capacity = capacity;
        this.active = true;
    }

    public void changeName(String name) {
        if (name == null || name.isBlank()) return;
        this.name = name;
    }

    public void deactivate() {
        if (active) {
            this.active = false;
        }
    }

    public void activate() {
        if (!active) {
            this.active = true;
        }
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

    @Override
    public boolean equals(Object o) {
        if (!(o instanceof Room room)) return false;
        return Objects.equals(id, room.id);
    }

    @Override
    public int hashCode() {
        return Objects.hashCode(id);
    }
}
