package com.specification.repositories;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.JpaSpecificationExecutor;

import com.specification.entites.DepartmentEntity;

public interface DepartmentRepository extends JpaRepository<DepartmentEntity, Long>,JpaSpecificationExecutor<DepartmentEntity>{

}
