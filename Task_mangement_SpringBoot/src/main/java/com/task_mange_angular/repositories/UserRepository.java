package com.task_mange_angular.repositories;

import com.task_mange_angular.entities.User;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
public interface UserRepository extends JpaRepository<User, Long> {
 static     Optional<User> findFirstByEmail(String username) {

    }
}
