package com.saas.customer_information.mapper;

import com.saas.customer_information.dto.item.ItemPriceDetailDto;
import com.saas.customer_information.dto.item.ItemRequestDto;
import com.saas.customer_information.dto.item.ItemResponseDto;
import com.saas.customer_information.model.Item;
import com.saas.customer_information.model.ItemPriceDetail;
import org.springframework.stereotype.Component;

import java.util.Collections;
import java.util.stream.Collectors;

@Component
public class ItemMapper {

    public Item toEntity(ItemRequestDto request) {
        if (request == null) return null;
        Item entity = new Item();
        entity.setItemCode(request.getItemCode());
        entity.setItemName(request.getItemName());
        entity.setPurchasePrice(request.getPurchasePrice());
        entity.setItemCategory(request.getItemCategory());
        entity.setUom(request.getUom());

        if (request.getPriceDetails() != null) {
            request.getPriceDetails().forEach(dto -> entity.addPriceDetail(toPriceDetailEntity(dto)));
        }
        return entity;
    }

    public ItemResponseDto toResponse(Item entity) {
        if (entity == null) return null;
        ItemResponseDto response = new ItemResponseDto();

        // Map Base fields
        response.setId(entity.getId());
        response.setTenantId(entity.getTenantId());
        response.setCreatedAt(entity.getCreatedAt());
        response.setCreatedBy(entity.getCreatedBy());
        response.setUpdatedAt(entity.getUpdatedAt());
        response.setUpdatedBy(entity.getUpdatedBy());

        // Map Item fields
        response.setItemCode(entity.getItemCode());
        response.setItemName(entity.getItemName());
        response.setPurchasePrice(entity.getPurchasePrice());
        response.setItemCategory(entity.getItemCategory());
        response.setUom(entity.getUom());

        response.setPriceDetails(entity.getPriceDetails() != null ?
                entity.getPriceDetails().stream().map(this::toPriceDetailDto).collect(Collectors.toList()) :
                Collections.emptyList());

        return response;
    }

    public void updateEntityFromDto(ItemRequestDto request, Item entity) {
        if (request == null || entity == null) return;

        entity.setItemCode(request.getItemCode());
        entity.setItemName(request.getItemName());
        entity.setPurchasePrice(request.getPurchasePrice());
        entity.setItemCategory(request.getItemCategory());
        entity.setUom(request.getUom());

        // Clear and re-add price details
        entity.getPriceDetails().clear();
        if (request.getPriceDetails() != null) {
            request.getPriceDetails().forEach(dto -> entity.addPriceDetail(toPriceDetailEntity(dto)));
        }
    }

    // --- Helper methods for nested Price Details ---

    private ItemPriceDetail toPriceDetailEntity(ItemPriceDetailDto dto) {
        if (dto == null) return null;
        ItemPriceDetail entity = new ItemPriceDetail();
        entity.setSalesUnitPrice(dto.getSalesUnitPrice());
        entity.setTaxType(dto.getTaxType());
        entity.setDate(dto.getDate());
        entity.setDescription(dto.getDescription());
        return entity;
    }

    private ItemPriceDetailDto toPriceDetailDto(ItemPriceDetail entity) {
        if (entity == null) return null;
        ItemPriceDetailDto dto = new ItemPriceDetailDto();
        dto.setId(entity.getId());
        dto.setSalesUnitPrice(entity.getSalesUnitPrice());
        dto.setTaxType(entity.getTaxType());
        dto.setDate(entity.getDate());
        dto.setDescription(entity.getDescription());
        return dto;
    }
}
