package com.leonardo.agenda_api.repository;

import com.leonardo.agenda_api.entity.User;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.UUID;

@Repository
public interface UserRepository extends JpaRepository<User, UUID> {
    boolean existsUserByEmail(String email);

    User findUserById(UUID id);

    User findUserByEmail(String email);
}
