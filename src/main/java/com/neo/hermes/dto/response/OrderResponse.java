package com.neo.hermes.dto.response;

import com.neo.hermes.enums.OrderStatus;
import lombok.*;
import java.time.LocalDateTime;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class OrderResponse {
    private Long id;
    private String customerName;
    private String customerEmail;
    private String deliveryAddress;
    private String items;
    private Double totalPrice;
    private OrderStatus status;
    private LocalDateTime orderTime;
    private String restaurantName;   // from relationship
}