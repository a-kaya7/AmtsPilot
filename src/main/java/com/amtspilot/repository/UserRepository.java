package com.amtspilot.repository;

import java.util.Optional;


import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import com.amtspilot.model.User;

/**
 * Spring Data JPA für User-Entity
 */
@Repository
public interface UserRepository extends JpaRepository<User, Long> {

	boolean existsByEmailIgnoreCase(String email);

	Optional<User> findByEmailIgnoreCase(String email);

	Optional<User> findByLogin(String login);

	Optional<User> findByAktivitätsKey(String aktivitätsKey);

	Optional<User> findByResetKey(String resetKey);
}
