package com.ra.ptit_cntt2_it210_ss15_ex3;

import jakarta.persistence.*;
import lombok.*;
import java.time.LocalDateTime;

@Entity
@Table(name = "orders")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class Order {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(name = "user_id", nullable = false)
    private Long userId;

    @Column(name = "total_amount", nullable = false)
    private Double totalAmount;

    @Column(name = "status", nullable = false)
    private String status;
    // Các giá trị: 'PROCESSING', 'CANCELLED', 'DELIVERED', 'SHIPPING'

    @Column(name = "created_at")
    private LocalDateTime createdAt;

    @Column(name = "stock_quantity")
    private Integer stockQuantity;


    @PrePersist
    protected void onCreate() {
        this.createdAt = LocalDateTime.now();
    }
}