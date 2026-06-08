package com.specification.repositories;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.JpaSpecificationExecutor;

import com.specification.entites.AddressEntity;

public interface AddressRepository extends JpaRepository<AddressEntity, Long>,JpaSpecificationExecutor<AddressEntity> {

}
