package net.noureddine.inventoryservice.entities;

import jakarta.persistence.*;
import lombok.*;
import net.noureddine.inventoryservice.enums.ProductStatus;

@Entity
@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
@Builder
public class Product {
    @Id
    @GeneratedValue
    private Long id;
    private  String name;
    private double price;
    private int quantity;
    private ProductStatus productStatus;
    @ManyToOne
    @JoinColumn(name = "category_id")
    private  Category category;

}
