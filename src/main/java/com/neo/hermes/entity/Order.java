package com.neo.hermes.entity;

import com.neo.hermes.enums.OrderStatus;
import jakarta.persistence.*;
        import jakarta.validation.constraints.*;
        import lombok.*;
        import java.time.LocalDateTime;

@Entity
@Table(name = "orders")
@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class Order {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @NotBlank
    @Size(min = 2, max = 100)
    @Column(nullable = false)
    private String customerName;

    @NotBlank
    @Email(message = "Invalid email format")
    @Column(nullable = false)
    private String customerEmail;

    @NotBlank
    @Size(min = 5, max = 200)
    @Column(nullable = false)
    private String deliveryAddress;

    @NotBlank
    @Size(min = 3, max = 500)
    @Column(nullable = false)
    private String items;   // e.g., "2x Pizza, 1x Pasta, 3x Coke"

    @NotNull
    @DecimalMin(value = "0.01", message = "Total must be greater than 0")
    @Column(nullable = false)
    private Double totalPrice;

    @Enumerated(EnumType.STRING)
    @Column(nullable = false)
    private OrderStatus status = OrderStatus.PENDING;

    @Column(updatable = false)
    private LocalDateTime orderTime;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "restaurant_id", nullable = false)
    private Restaurant restaurant;

    @PrePersist
    protected void onCreate() {
        orderTime = LocalDateTime.now();
    }
}