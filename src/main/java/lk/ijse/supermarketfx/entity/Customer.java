package lk.ijse.supermarketfx.entity;

import jakarta.persistence.*;
import lombok.*;

/**
 * --------------------------------------------
 * Author: Shamodha Sahan
 * GitHub: https://github.com/shamodhas
 * Website: https://shamodha.com
 * --------------------------------------------
 * Created: 7/1/2025 10:27 AM
 * Project: Supermarket-layered
 * --------------------------------------------
 **/

@AllArgsConstructor
@NoArgsConstructor
@Data // - getter, setter, to_String
@Entity
@Getter
@Setter
@Table (name = "customers")
public class Customer {
    @Id
    @Column (name = "customer_id")
    private String id;

    @Column (name = "customer_name", nullable = false)
    private String name;

    @Column (nullable = false, unique = true)
    private String nic;

    @Column (nullable = false, unique = true)
    private String email;

    @Column (length = 15)
    private String phone;


}
