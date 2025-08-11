
// Enhanced UserRepository.java
package com.caligolddrive.caligolddrive.repository;

import com.caligolddrive.caligolddrive.entity.Role;
import com.caligolddrive.caligolddrive.entity.User;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
public interface UserRepository extends JpaRepository<User, Long> {
    Optional<User> findByEmail(String email);
    boolean existsByEmail(String email);
    
    @Query("SELECT COUNT(u) FROM User u JOIN u.roles r WHERE r.name = :roleName")
    long countByRoles_Name(Role.RoleName roleName);
}