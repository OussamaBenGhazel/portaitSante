package com.arabsoft.portait.repository;

import com.arabsoft.portait.model.User;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
public interface UserRepository extends JpaRepository<User, Long> {
    
    Optional<User> findByNumId(String numId);
    
    boolean existsByNumId(String numId);
}
