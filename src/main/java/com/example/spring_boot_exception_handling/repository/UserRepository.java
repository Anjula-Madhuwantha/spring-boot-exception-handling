package com.example.spring_boot_exception_handling.repository;

import com.example.spring_boot_exception_handling.model.User;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface UserRepository extends JpaRepository<User, Long> {
}
