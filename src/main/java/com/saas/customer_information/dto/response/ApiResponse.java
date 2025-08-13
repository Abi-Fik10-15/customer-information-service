package com.saas.customer_information.dto.response;

import com.fasterxml.jackson.annotation.JsonInclude;
import lombok.Getter;
import lombok.Setter;
import org.springframework.http.HttpStatus;

/**
 * A generic, standardized wrapper for all API responses.
 *
 * @param <T> The type of the data payload included in the response.
 */
@Getter
@Setter
@JsonInclude(JsonInclude.Include.NON_NULL) // Don't include null fields in the JSON
public class ApiResponse<T> {

    private boolean success;
    private String message;
    private int status;
    private T data;

    // Constructor for success responses (with data)
    public ApiResponse(T data, String message) {
        this.success = true;
        this.status = HttpStatus.OK.value();
        this.message = message;
        this.data = data;
    }

    // Constructor for success responses (without data, e.g., for delete operations)
    public ApiResponse(String message) {
        this.success = true;
        this.status = HttpStatus.OK.value();
        this.message = message;
    }

    // Static factory method for creating error responses
    public static <T> ApiResponse<T> error(String message, HttpStatus status) {
        ApiResponse<T> response = new ApiResponse<>(null, message);
        response.setSuccess(false);
        response.setStatus(status.value());
        return response;
    }
}
