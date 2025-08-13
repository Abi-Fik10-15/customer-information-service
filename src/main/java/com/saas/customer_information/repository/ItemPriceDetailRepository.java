package com.saas.customer_information.repository;

import com.saas.customer_information.model.ItemPriceDetail;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.UUID;

/**
 * Spring Data JPA repository for the ItemPriceDetail entity.
 */
@Repository
public interface ItemPriceDetailRepository extends JpaRepository<ItemPriceDetail, UUID> {
}
