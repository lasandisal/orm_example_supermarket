package lk.ijse.supermarketfx.entity;

import jakarta.persistence.*;
import lombok.*;

import java.sql.Date;
import java.util.List;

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

@Table(name = "orders")
public class Order {
    @Id
    private String id;
    private String customerId;
    private Date orderDate;

    @ManyToOne
    @JoinColumn (name = "cusId")
    private Customer customer;

    @OneToMany(mappedBy = "order", cascade = CascadeType.ALL)
    private List<OrderDetail>orderDetails;

}
