package com.saas.customer_information.repository;

import com.saas.customer_information.model.AdditionalInfo;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.UUID;

/**
 * Spring Data JPA repository for the AdditionalInfo entity.
 */
@Repository
public interface AdditionalInfoRepository extends JpaRepository<AdditionalInfo, UUID> {
}
