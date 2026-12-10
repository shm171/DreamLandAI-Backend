package org.shm171.dreamlandai.repository;

import org.shm171.dreamlandai.entity.Account;
import org.springframework.data.jpa.repository.JpaRepository;

public interface AccountRepository extends JpaRepository<Account,Long> {
    boolean existsByEmail(String email);
}
