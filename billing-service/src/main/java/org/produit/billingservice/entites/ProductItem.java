package org.produit.billingservice.entites;

import jakarta.persistence.*;
import lombok.*;
import org.produit.billingservice.model.Product;

@Entity @Getter @Setter
@NoArgsConstructor @AllArgsConstructor @Builder
public class ProductItem {
    @Id @GeneratedValue
    private Long id;
    private long productId;
    @ManyToOne
    private Bill bill;
    private int quantity;
    private double unitPrice;
    @Transient
    private Product product;
}
