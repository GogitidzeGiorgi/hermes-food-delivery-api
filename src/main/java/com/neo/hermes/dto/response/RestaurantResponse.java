package com.neo.hermes.dto.response;

import lombok.*;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class RestaurantResponse {
    private Long id;
    private String name;
    private String address;
    private String phone;
    private String cuisine;
    private Integer rating;
    private Boolean isOpen;
    private Integer totalOrders;   // calculated count
}
