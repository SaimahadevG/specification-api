package com.specification.repositories;

import java.util.Optional;

import org.springframework.data.jpa.repository.EntityGraph;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.JpaSpecificationExecutor;

import com.specification.entites.DoctorEntity;

public interface DoctorRepository extends JpaRepository<DoctorEntity, Long>,JpaSpecificationExecutor<DoctorEntity> {

	@EntityGraph(attributePaths = {"department","appointments","address"})
	Optional<DoctorEntity> findById(Long id);
}
