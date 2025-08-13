package com.saas.customer_information.mapper;

import com.saas.customer_information.dto.customer.AddressDto;
import com.saas.customer_information.dto.customer.AdditionalInfoDto;
import com.saas.customer_information.dto.customer.CustomerRequest;
import com.saas.customer_information.dto.customer.CustomerResponse;
import com.saas.customer_information.model.AdditionalInfo;
import com.saas.customer_information.model.Customer;
import com.saas.customer_information.model.CustomerAddress;
import org.springframework.stereotype.Component;

import java.util.Collections;
import java.util.stream.Collectors;

/**
 * A manual mapper component for converting between Customer entities and DTOs.
 * This class is responsible for all transformation logic for the customer feature.
 */
@Component
public class CustomerMapper {

    /**
     * Converts a CustomerRequest DTO to a Customer entity.
     *
     * @param request The source DTO.
     * @return The mapped Customer entity.
     */
    public Customer toEntity(CustomerRequest request) {
        if (request == null) {
            return null;
        }
        Customer customer = new Customer();

        // Map main fields from DTO to Entity
        customer.setCustomerName(request.getCustomerName());
        customer.setTinNo(request.getTinNo());
        customer.setVatNo(request.getVatNo());
        customer.setTradeName(request.getTradeName());
        customer.setCustomerType(request.getCustomerType());
        customer.setBusinessType(request.getBusinessType());
        customer.setContactPerson(request.getContactPerson());
        customer.setTradeLicenseIssuedDate(request.getTradeLicenseIssuedDate());
        customer.setTradeBusinessLicenseNo(request.getTradeBusinessLicenseNo());
        customer.setRegistrationDate(request.getRegistrationDate());

        // Map nested address DTOs to address entities
        if (request.getAddresses() != null) {
            request.getAddresses().forEach(dto -> customer.addAddress(toAddressEntity(dto)));
        }
        // Map nested additional info DTOs to additional info entities
        if (request.getAdditionalInfos() != null) {
            request.getAdditionalInfos().forEach(dto -> customer.addAdditionalInfo(toAdditionalInfoEntity(dto)));
        }

        return customer;
    }

    /**
     * Converts a Customer entity to a CustomerResponse DTO.
     *
     * @param entity The source Customer entity.
     * @return The mapped CustomerResponse DTO.
     */
    public CustomerResponse toResponse(Customer entity) {
        if (entity == null) {
            return null;
        }
        CustomerResponse response = new CustomerResponse();

        // Map audit and ID fields from Base entity
        response.setId(entity.getId());
        response.setTenantId(entity.getTenantId());
        response.setCreatedAt(entity.getCreatedAt());
        response.setCreatedBy(entity.getCreatedBy());
        response.setUpdatedAt(entity.getUpdatedAt());
        response.setUpdatedBy(entity.getUpdatedBy());

        // Map main Customer fields
        response.setCustomerName(entity.getCustomerName());
        response.setTinNo(entity.getTinNo());
        response.setVatNo(entity.getVatNo());
        response.setTradeName(entity.getTradeName());
        response.setCustomerType(entity.getCustomerType());
        response.setBusinessType(entity.getBusinessType());
        response.setContactPerson(entity.getContactPerson());
        response.setTradeLicenseIssuedDate(entity.getTradeLicenseIssuedDate());
        response.setTradeBusinessLicenseNo(entity.getTradeBusinessLicenseNo());
        response.setRegistrationDate(entity.getRegistrationDate());

        // Map nested address entities to address DTOs
        response.setAddresses(entity.getAddresses() != null ?
                entity.getAddresses().stream().map(this::toAddressDto).collect(Collectors.toList()) :
                Collections.emptyList());

        // Map nested additional info entities to DTOs
        response.setAdditionalInfos(entity.getAdditionalInfos() != null ?
                entity.getAdditionalInfos().stream().map(this::toAdditionalInfoDto).collect(Collectors.toList()) :
                Collections.emptyList());

        return response;
    }

    /**
     * Updates an existing Customer entity from a CustomerRequest DTO.
     *
     * @param request The source DTO with new data.
     * @param entity  The target entity to be updated.
     */
    public void updateEntityFromDto(CustomerRequest request, Customer entity) {
        if (request == null || entity == null) {
            return;
        }

        // Update primitive and simple fields
        entity.setCustomerName(request.getCustomerName());
        entity.setTinNo(request.getTinNo());
        entity.setVatNo(request.getVatNo());
        entity.setTradeName(request.getTradeName());
        entity.setCustomerType(request.getCustomerType());
        entity.setBusinessType(request.getBusinessType());
        entity.setContactPerson(request.getContactPerson());
        entity.setTradeLicenseIssuedDate(request.getTradeLicenseIssuedDate());
        entity.setTradeBusinessLicenseNo(request.getTradeBusinessLicenseNo());
        entity.setRegistrationDate(request.getRegistrationDate());

        // A simple strategy for updating collections is to clear and re-add.
        // This works well with JPA's `orphanRemoval=true` setting.
        if (entity.getAddresses() != null) {
            entity.getAddresses().clear();
        }
        if (request.getAddresses() != null) {
            request.getAddresses().forEach(dto -> entity.addAddress(toAddressEntity(dto)));
        }

        if (entity.getAdditionalInfos() != null) {
            entity.getAdditionalInfos().clear();
        }
        if (request.getAdditionalInfos() != null) {
            request.getAdditionalInfos().forEach(dto -> entity.addAdditionalInfo(toAdditionalInfoEntity(dto)));
        }
    }

    // --- Helper Methods for Nested Objects ---

    private CustomerAddress toAddressEntity(AddressDto dto) {
        if (dto == null) return null;
        CustomerAddress entity = new CustomerAddress();
        // ID is not set here, as it's for creating new entities or will be handled by JPA
        entity.setAddress(dto.getAddress());
        entity.setHouseNo(dto.getHouseNo());
        entity.setMobileNo(dto.getMobileNo());
        entity.setPoBox(dto.getPoBox());
        return entity;
    }

    private AddressDto toAddressDto(CustomerAddress entity) {
        if (entity == null) return null;
        AddressDto dto = new AddressDto();
        dto.setId(entity.getId());
        dto.setAddress(entity.getAddress());
        dto.setHouseNo(entity.getHouseNo());
        dto.setMobileNo(entity.getMobileNo());
        dto.setPoBox(entity.getPoBox());
        return dto;
    }

    private AdditionalInfo toAdditionalInfoEntity(AdditionalInfoDto dto) {
        if (dto == null) return null;
        AdditionalInfo entity = new AdditionalInfo();
        entity.setInfoKey(dto.getInfoKey());
        entity.setInfoValue(dto.getInfoValue());
        return entity;
    }

    private AdditionalInfoDto toAdditionalInfoDto(AdditionalInfo entity) {
        if (entity == null) return null;
        AdditionalInfoDto dto = new AdditionalInfoDto();
        dto.setId(entity.getId());
        dto.setInfoKey(entity.getInfoKey());
        dto.setInfoValue(entity.getInfoValue());
        return dto;
    }
}