package lk.ijse.supermarketfx.entity;

import jakarta.persistence.*;
import lombok.*;

import java.math.BigDecimal;

/**
 * --------------------------------------------
 * Author: Shamodha Sahan
 * GitHub: https://github.com/shamodhas
 * Website: https://shamodha.com
 * --------------------------------------------
 * Created: 7/1/2025 10:28 AM
 * Project: Supermarket-layered
 * --------------------------------------------
 **/

@AllArgsConstructor
@NoArgsConstructor
@Data
@Entity
@Getter
@Setter

@Table(name = "order_details")
public class OrderDetail {
    @Id
    // bcz this is an associate entity
    @GeneratedValue(strategy = GenerationType.IDENTITY) // or using composite
    private String orderId;
//    private String itemId;
    @ManyToOne
    @JoinColumn(name = "item_code")
    private Item item;

    private int quantity;
    private BigDecimal price;

    @ManyToOne
    private Order order;
}
