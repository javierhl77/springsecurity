package com.todocode.springsecurity.repository;

import com.todocode.springsecurity.model.Permission;
import org.springframework.data.jpa.repository.JpaRepository;

public interface IPermissionRepository extends JpaRepository<Permission, Long>{
}
