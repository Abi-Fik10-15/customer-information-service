package com.saas.customer_information.service.impl;

import com.saas.customer_information.dto.item.ItemRequestDto;
import com.saas.customer_information.dto.item.ItemResponseDto;
import com.saas.customer_information.dto.response.ApiResponse;
import com.saas.customer_information.mapper.ItemMapper;
import com.saas.customer_information.model.Item;
import com.saas.customer_information.repository.ItemRepository;
import com.saas.customer_information.service.ItemService;
import com.saas.customer_information.specification.BaseSpecification; // Import the specification utility
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.domain.Specification; // Import Specification
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.UUID;

@Service
@RequiredArgsConstructor
@Slf4j
public class ItemServiceImpl implements ItemService {

    private final ItemRepository itemRepository;
    private final ItemMapper itemMapper;

    @Override
    @Transactional
    public ApiResponse<ItemResponseDto> createItem(UUID tenantId, ItemRequestDto request) {
        log.info("Creating item with code '{}' for tenant {}", request.getItemCode(), tenantId);
        if (itemRepository.existsByItemCodeAndTenantId(request.getItemCode(), tenantId)) {
            return ApiResponse.error("An item with this code already exists.", HttpStatus.CONFLICT);
        }
        Item item = itemMapper.toEntity(request);
        Item savedItem = itemRepository.save(item);
        return new ApiResponse<>(itemMapper.toResponse(savedItem), "Item created successfully.");
    }

    @Override
    @Transactional(readOnly = true)
    public ApiResponse<ItemResponseDto> getItemById(UUID tenantId, UUID itemId) {
        return itemRepository.findByIdAndTenantId(itemId, tenantId)
                .map(itemMapper::toResponse)
                .map(dto -> new ApiResponse<>(dto, "Item retrieved successfully."))
                .orElseGet(() -> ApiResponse.error("Item not found.", HttpStatus.NOT_FOUND));
    }

    @Override
    @Transactional(readOnly = true)
    public Page<ItemResponseDto> getAllItemsByTenant(UUID tenantId, Pageable pageable) {
        log.info("Fetching all items for tenantId: {}", tenantId);

        // [SECURE] Create and apply the tenantId specification.
        Specification<Item> spec = BaseSpecification.hasTenantId(tenantId);
        Page<Item> itemPage = itemRepository.findAll(spec, pageable);

        return itemPage.map(itemMapper::toResponse);
    }

    @Override
    @Transactional
    public ApiResponse<ItemResponseDto> updateItem(UUID itemId, UUID tenantId, ItemRequestDto request) {
        return itemRepository.findByIdAndTenantId(itemId, tenantId)
                .map(existingItem -> {
                    if (!existingItem.getItemCode().equals(request.getItemCode()) &&
                            itemRepository.existsByItemCodeAndTenantId(request.getItemCode(), tenantId)) {
                        return ApiResponse.<ItemResponseDto>error("Another item with this code already exists.", HttpStatus.CONFLICT);
                    }
                    itemMapper.updateEntityFromDto(request, existingItem);
                    Item updatedItem = itemRepository.save(existingItem);
                    return new ApiResponse<>(itemMapper.toResponse(updatedItem), "Item updated successfully.");
                })
                .orElseGet(() -> ApiResponse.error("Item not found.", HttpStatus.NOT_FOUND));
    }

    @Override
    @Transactional
    public ApiResponse<Void> deleteItem(UUID itemId, UUID tenantId) {
        return itemRepository.findByIdAndTenantId(itemId, tenantId)
                .map(item -> {
                    itemRepository.delete(item);
                    return new ApiResponse<Void>("Item deleted successfully.");
                })
                .orElseGet(() -> ApiResponse.error("Item not found.", HttpStatus.NOT_FOUND));
    }
}