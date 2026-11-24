package br.com.gbrlo.roomsbook.room.infrastructure.persistence;

import org.springframework.data.jpa.repository.JpaRepository;

public interface RoomJpaRepository extends JpaRepository<RoomJpaEntity, Long> {
}
