package com.saas.customer_information.specification;

import com.saas.customer_information.model.Base;
import org.springframework.data.jpa.domain.Specification;
import org.springframework.stereotype.Component;

import java.util.UUID;

/**
 * A utility class for creating common JPA Specifications.
 */
@Component
public class BaseSpecification {

    /**
     * Creates a JPA Specification to filter entities by their tenantId.
     * This is the core of our multi-tenancy data security.
     *
     * @param tenantId The UUID of the tenant to filter by.
     * @param <T> The type of the entity, which must extend Base.
     * @return A Specification that can be used in repository queries.
     */
    public static <T extends Base> Specification<T> hasTenantId(UUID tenantId) {
        return (root, query, criteriaBuilder) -> {
            if (tenantId == null) {
                // This should ideally never happen in a secure context,
                // but as a safeguard, return a predicate that finds nothing.
                return criteriaBuilder.disjunction();
            }
            return criteriaBuilder.equal(root.get("tenantId"), tenantId);
        };
    }
}
