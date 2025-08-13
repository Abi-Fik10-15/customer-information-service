package com.saas.customer_information.service;

import com.saas.customer_information.dto.item.ItemRequestDto;
import com.saas.customer_information.dto.item.ItemResponseDto;
import com.saas.customer_information.dto.response.ApiResponse;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;

import java.util.UUID;

public interface ItemService {

    ApiResponse<ItemResponseDto> createItem(UUID tenantId, ItemRequestDto request);

    ApiResponse<ItemResponseDto> getItemById(UUID tenantId, UUID itemId);

    Page<ItemResponseDto> getAllItemsByTenant(UUID tenantId, Pageable pageable);

    ApiResponse<ItemResponseDto> updateItem(UUID itemId, UUID tenantId, ItemRequestDto request);

    ApiResponse<Void> deleteItem(UUID itemId, UUID tenantId);
}