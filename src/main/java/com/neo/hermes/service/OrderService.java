package com.neo.hermes.service;

import com.neo.hermes.dto.request.OrderRequest;
import com.neo.hermes.dto.response.OrderResponse;
import com.neo.hermes.entity.Order;
import com.neo.hermes.entity.Restaurant;
import com.neo.hermes.enums.OrderStatus;
import com.neo.hermes.exception.ResourceNotFoundException;
import com.neo.hermes.repository.OrderRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;
import org.springframework.transaction.annotation.Transactional;
@Service
@RequiredArgsConstructor
@Transactional

/**
 * Handles business logic for customer orders.
 */

public class OrderService {

    private final OrderRepository orderRepository;
    private final RestaurantService restaurantService;

    /**
     * Creates a new order.
     */

    public OrderResponse create(OrderRequest req) {
        Restaurant restaurant = restaurantService.getRestaurantOrThrow(req.getRestaurantId());

        Order order = Order.builder()
                .customerName(req.getCustomerName())
                .customerEmail(req.getCustomerEmail())
                .deliveryAddress(req.getDeliveryAddress())
                .items(req.getItems())
                .totalPrice(req.getTotalPrice())
                .status(OrderStatus.PENDING)
                .restaurant(restaurant)
                .build();

        return toResponse(orderRepository.save(order));
    }

    public List<OrderResponse> findAll() {
        return orderRepository.findAll().stream()
                .map(this::toResponse)
                .toList();
    }

    public OrderResponse findById(Long id) {
        return toResponse(getOrderOrThrow(id));
    }

    public List<OrderResponse> findByRestaurantId(Long restaurantId) {
        restaurantService.getRestaurantOrThrow(restaurantId);
        return orderRepository.findByRestaurantId(restaurantId).stream()
                .map(this::toResponse)
                .toList();
    }

    public List<OrderResponse> findByStatus(OrderStatus status) {
        return orderRepository.findByStatus(status).stream()
                .map(this::toResponse)
                .toList();
    }

    public List<OrderResponse> findByCustomerEmail(String email) {
        return orderRepository.findByCustomerEmail(email).stream()
                .map(this::toResponse)
                .toList();
    }

    public OrderResponse updateStatus(Long id, OrderStatus newStatus) {
        Order order = getOrderOrThrow(id);
        order.setStatus(newStatus);
        return toResponse(orderRepository.save(order));
    }

    public OrderResponse update(Long id, OrderRequest req) {
        Order order = getOrderOrThrow(id);
        order.setCustomerName(req.getCustomerName());
        order.setCustomerEmail(req.getCustomerEmail());
        order.setDeliveryAddress(req.getDeliveryAddress());
        order.setItems(req.getItems());
        order.setTotalPrice(req.getTotalPrice());
        return toResponse(orderRepository.save(order));
    }

    public void delete(Long id) {
        getOrderOrThrow(id);
        orderRepository.deleteById(id);
    }

    private Order getOrderOrThrow(Long id) {
        return orderRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException(
                        "Order not found with id: " + id));
    }

    private OrderResponse toResponse(Order o) {
        return OrderResponse.builder()
                .id(o.getId())
                .customerName(o.getCustomerName())
                .customerEmail(o.getCustomerEmail())
                .deliveryAddress(o.getDeliveryAddress())
                .items(o.getItems())
                .totalPrice(o.getTotalPrice())
                .status(o.getStatus())
                .orderTime(o.getOrderTime())
                .restaurantName(o.getRestaurant().getName())
                .build();
    }
}