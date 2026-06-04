package com.roombooking.repository;

import com.roombooking.entity.User;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import java.util.Optional;

/**
 * USER REPOSITORY
 *
 * JpaRepository gives us FREE database methods:
 *   - save(user)         : INSERT or UPDATE
 *   - findById(id)       : SELECT by primary key
 *   - findAll()          : SELECT all users
 *   - delete(user)       : DELETE
 *   - count()            : COUNT(*)
 *   and many more!
 *
 * We just need to define custom queries using method names.
 * Spring Data JPA reads the method name and writes the SQL!
 */
@Repository
public interface UserRepository extends JpaRepository<User, Long> {

    /**
     * Spring reads "findByEmail" and generates:
     *   SELECT * FROM users WHERE email = ?
     *
     * Returns Optional<User> so we can handle "not found" safely.
     */
    Optional<User> findByEmail(String email);

    /**
     * Check if email already exists:
     *   SELECT COUNT(*) > 0 FROM users WHERE email = ?
     */
    boolean existsByEmail(String email);
}
