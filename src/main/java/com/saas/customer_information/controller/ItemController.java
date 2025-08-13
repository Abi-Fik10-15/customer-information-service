package com.saas.customer_information.controller;

import com.saas.customer_information.dto.item.ItemRequestDto;
import com.saas.customer_information.dto.item.ItemResponseDto;
import com.saas.customer_information.dto.response.ApiResponse;
import com.saas.customer_information.service.ItemService;
import com.saas.customer_information.utility.SecurityUtil;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.AccessDeniedException;
import org.springframework.web.bind.annotation.*;

import java.util.UUID;

@RestController
@RequestMapping("/api/items")
@RequiredArgsConstructor
@Tag(name = "Sales Item Registration", description = "API endpoints for managing sales items and their prices")
public class ItemController {

    private final ItemService itemService;
    private final SecurityUtil securityUtil;

    @PostMapping
    public ResponseEntity<ApiResponse<ItemResponseDto>> createItem(
            @Valid @RequestBody ItemRequestDto request) {

        // Correctly use the user's SecurityUtil which returns a String
        UUID tenantId = parseTenantId(securityUtil.getTenantId());

        ApiResponse<ItemResponseDto> response = itemService.createItem(tenantId, request);
        HttpStatus status = response.isSuccess() ? HttpStatus.CREATED : HttpStatus.valueOf(response.getStatus());
        return new ResponseEntity<>(response, status);
    }

    @GetMapping
    public ResponseEntity<Page<ItemResponseDto>> getAllItems(Pageable pageable) {
        UUID tenantId = parseTenantId(securityUtil.getTenantId());

        return ResponseEntity.ok(itemService.getAllItemsByTenant(tenantId, pageable));
    }

    @GetMapping("/{itemId}")
    public ResponseEntity<ApiResponse<ItemResponseDto>> getItemById(@PathVariable UUID itemId) {
        UUID tenantId = parseTenantId(securityUtil.getTenantId());

        ApiResponse<ItemResponseDto> response = itemService.getItemById(tenantId, itemId);
        return new ResponseEntity<>(response, HttpStatus.valueOf(response.getStatus()));
    }

    @PutMapping("/{itemId}")
    public ResponseEntity<ApiResponse<ItemResponseDto>> updateItem(
            @PathVariable UUID itemId,
            @Valid @RequestBody ItemRequestDto request) {
        UUID tenantId = parseTenantId(securityUtil.getTenantId());

        ApiResponse<ItemResponseDto> response = itemService.updateItem(itemId, tenantId, request);
        return new ResponseEntity<>(response, HttpStatus.valueOf(response.getStatus()));
    }

    @DeleteMapping("/{itemId}")
    public ResponseEntity<ApiResponse<Void>> deleteItem(@PathVariable UUID itemId) {
        UUID tenantId = parseTenantId(securityUtil.getTenantId());

        ApiResponse<Void> response = itemService.deleteItem(itemId, tenantId);
        return new ResponseEntity<>(response, HttpStatus.valueOf(response.getStatus()));
    }

    /**
     * Helper method to safely parse the tenant ID string from the security utility.
     * @param tenantIdString The tenant ID as a string.
     * @return The tenant ID as a UUID.
     * @throws AccessDeniedException if the string is null or not a valid UUID.
     */
    private UUID parseTenantId(String tenantIdString) {
        if (tenantIdString == null) {
            throw new AccessDeniedException("Tenant ID not found in token.");
        }
        try {
            return UUID.fromString(tenantIdString);
        } catch (IllegalArgumentException e) {
            throw new AccessDeniedException("Invalid Tenant ID format in token.");
        }
    }
}
