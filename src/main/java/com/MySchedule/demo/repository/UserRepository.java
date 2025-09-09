package com.MySchedule.demo.repository;

import com.MySchedule.demo.entity.User;
import com.MySchedule.demo.entity.enums.Role;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;
import java.util.Optional;

public interface UserRepository extends JpaRepository<User, Integer> {
    User findByUsername(String username);
    List<User> findAllByRole(Role role);
    Optional<User> findByEmail(String email);
}
