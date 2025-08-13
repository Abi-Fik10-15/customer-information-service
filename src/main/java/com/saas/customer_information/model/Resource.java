package com.saas.customer_information.model;

import com.saas.customer_information.enums.ResourceStatus;
import jakarta.persistence.*; // [CHANGED] Import JPA annotations
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.EqualsAndHashCode;
import lombok.NoArgsConstructor;

import java.util.HashSet;
import java.util.Set;

@EqualsAndHashCode(callSuper = true)
@Entity // [CHANGED] Marks this class as a database entity.
@Table(name = "resources") // [CHANGED] Specifies the table name for MySQL.
@Data
@AllArgsConstructor
@NoArgsConstructor
public class Resource extends Base {

    @Column(nullable = false)
    private String resourceName;

    @Enumerated(EnumType.STRING) // [ADDED] Stores the enum as a String for better readability.
    @Column(nullable = false)
    private ResourceStatus status;

    // [ADDED] This maps the Set of Strings to a separate "resource_roles" table.
    @ElementCollection(fetch = FetchType.EAGER)
    @CollectionTable(name = "resource_roles", joinColumns = @JoinColumn(name = "resource_id"))
    @Column(name = "role")
    private Set<String> requiredRoles = new HashSet<>();

    @Column(nullable = false)
    private String tenantAbbreviatedName;

    private String description;
}