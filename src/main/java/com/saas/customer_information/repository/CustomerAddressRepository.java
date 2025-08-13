package com.saas.customer_information.repository;

import com.saas.customer_information.model.CustomerAddress;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.UUID;

/**
 * Spring Data JPA repository for the CustomerAddress entity.
 */
@Repository
public interface CustomerAddressRepository extends JpaRepository<CustomerAddress, UUID> {
}
