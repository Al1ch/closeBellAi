package com.closebellchat.infrastructure.persistence.jpa.repository;

import com.closebellchat.infrastructure.persistence.jpa.entity.MessageJpaEntity;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;
import java.util.UUID;

public interface MessageJpaRepository extends JpaRepository<MessageJpaEntity, UUID> {

    List<MessageJpaEntity> findByRoomIdOrderBySentAtAsc(UUID roomId);
}
