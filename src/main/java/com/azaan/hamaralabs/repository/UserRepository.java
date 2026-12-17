package com.azaan.hamaralabs.repository;

import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.azaan.hamaralabs.entity.User;

@Repository
public interface UserRepository extends JpaRepository<User, Long> {

    Optional<User> findByEmail(String email);

    Optional<User> findByRollNo(String rollNo);

    boolean existsByEmail(String email);

    boolean existsByRollNo(String rollNo);

}