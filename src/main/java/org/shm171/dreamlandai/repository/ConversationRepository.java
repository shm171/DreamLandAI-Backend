package org.shm171.dreamlandai.repository;

import org.shm171.dreamlandai.entity.Conversation;
import org.springframework.data.jpa.repository.JpaRepository;

public interface ConversationRepository extends JpaRepository<Conversation,Long> {
}
