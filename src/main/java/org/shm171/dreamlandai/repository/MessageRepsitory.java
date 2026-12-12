package org.shm171.dreamlandai.repository;

import org.shm171.dreamlandai.entity.Message;
import org.springframework.data.jpa.repository.JpaRepository;

public interface MessageRepsitory extends JpaRepository<Message,Long> {
}
