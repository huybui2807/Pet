package com.example.pet.repository;

import com.example.pet.entity.Users;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
public interface UsersRepository extends JpaRepository<Users, Integer> {

    Optional<Users> findById(int id);

    boolean existsByEmailIgnoreCase(String email);

}
