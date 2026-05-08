package com.todocode.springsecurity.repository;

import com.todocode.springsecurity.model.UserSec;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

public interface IUserRepository extends JpaRepository<UserSec,Long> {

    Optional<UserSec> findUserEntityByUsername(String username);
}
