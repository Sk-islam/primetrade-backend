package com.bproj.main.repository;

import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;

import com.bproj.main.model.User_Test;

public interface UserRepositoryTest extends JpaRepository<User_Test, Long>
{
    Optional<User_Test> findByEmail(String email);


}
