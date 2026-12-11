package kh.edu.istad.m1b02restfulapi.repository;

import kh.edu.istad.m1b02restfulapi.model.User;
import org.springframework.data.domain.Example;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;
import java.util.Optional;
import java.util.UUID;

public interface UserRepository extends JpaRepository<User, UUID> {

    boolean existsByUsername(String username);

    Optional<User> findByUsername(String username);

    List<User> findByFullNameStartsWithIgnoreCase(String fullName);

    List<User> findByFullNameContainsIgnoreCase(String fullName);
}
