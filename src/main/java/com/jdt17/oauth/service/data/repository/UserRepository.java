package com.jdt17.oauth.service.data.repository;

import com.jdt17.oauth.service.data.module.UserDTO;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;
import java.util.UUID;

@Repository
public interface UserRepository extends JpaRepository<UserDTO, UUID> {

    /**
     * Find a user by their email address.
     * Used during registration to check for duplicate emails,
     * and during login to look up credentials.
     */
    Optional<UserDTO> findByUsersEmail(String email);
}