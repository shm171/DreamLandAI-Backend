package org.shm171.dreamlandai.repository;

import org.shm171.dreamlandai.entity.Profile;
import org.springframework.data.jpa.repository.JpaRepository;

public interface ProfileRepository extends JpaRepository<Profile,Long> {
}
