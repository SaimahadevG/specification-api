package com.specification.repositories;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.JpaSpecificationExecutor;

import com.specification.entites.DoctorEntity;

public interface DoctorRepository extends JpaRepository<DoctorEntity, Long>,JpaSpecificationExecutor<DoctorEntity> {

}
