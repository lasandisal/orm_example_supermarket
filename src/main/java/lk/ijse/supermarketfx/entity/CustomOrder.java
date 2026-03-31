package lk.ijse.supermarketfx.entity;

import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import lombok.*;

import java.sql.Date;
import java.util.List;

/**
 * --------------------------------------------
 * Author: Shamodha Sahan
 * GitHub: https://github.com/shamodhas
 * Website: https://shamodha.com
 * --------------------------------------------
 * Created: 7/11/2025 9:30 AM
 * Project: Supermarket-layered
 * --------------------------------------------
 **/

@AllArgsConstructor
@NoArgsConstructor
@Data
@Entity
@Getter
@Setter
public class CustomOrder {
    @Id
    public String orderId;

    public Date orderDate;
    public String customerId;
    public String customerName;
    public String customerNIc;
    public String customerEmail;
    public String customerPhone;

    public List<CustomOrderDetails> orderDetailsList;
}
