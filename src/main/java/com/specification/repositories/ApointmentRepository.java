package com.specification.repositories;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.JpaSpecificationExecutor;

import com.specification.entites.AppointmentEntity;

public interface ApointmentRepository extends JpaRepository<AppointmentEntity, Long>,JpaSpecificationExecutor<AppointmentEntity> {

}
