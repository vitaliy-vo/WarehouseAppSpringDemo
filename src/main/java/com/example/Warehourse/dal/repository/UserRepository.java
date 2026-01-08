package com.example.Warehourse.dal.repository;

import com.example.Warehourse.dal.repository.entity.UserEntity;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface UserRepository extends JpaRepository<UserEntity, Long> {
    Optional<UserEntity> findByLogin(String login);
    List<UserEntity> findByActive(boolean active);
    long countByActiveTrue();

}
