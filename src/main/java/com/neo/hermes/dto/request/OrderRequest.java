package com.neo.hermes.dto.request;

import jakarta.validation.constraints.*;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;

@Data
public class OrderRequest {

    @NotBlank(message = "Customer name is required")
    @Size(min = 2, max = 100)
    @Schema(description = "Customer full name")
    @NotBlank
    private String customerName;

    @NotBlank(message = "Email is required")
    @Email(message = "Invalid email format")
    @Schema(description = "Customer email address")
    @Email
    private String customerEmail;

    @NotBlank(message = "Delivery address is required")
    @Size(min = 5, max = 200)
    private String deliveryAddress;

    @NotBlank(message = "Items list is required")
    @Size(min = 3, max = 500, message = "Items must be between 3 and 500 characters")
    private String items;

    @NotNull(message = "Total price is required")
    @DecimalMin(value = "0.01", message = "Total must be greater than 0")
    private Double totalPrice;

    @NotNull(message = "Restaurant ID is required")
    private Long restaurantId;
}