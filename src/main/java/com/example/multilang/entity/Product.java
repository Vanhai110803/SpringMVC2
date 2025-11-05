package com.example.multilang.entity;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.ToString;

import jakarta.persistence.*;
import java.math.BigDecimal;
import java.util.HashSet;
import java.util.Set;

@Entity
@Table(name = "Product")
@Data
@NoArgsConstructor
@AllArgsConstructor
public class Product {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "ProductID")
    private Integer productId;

    @Column(name = "Price", nullable = false, precision = 10, scale = 2)
    private BigDecimal price;

    @Column(name = "Weight", precision = 4, scale = 2)
    private BigDecimal weight;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "ProductCategoryID")
    @ToString.Exclude
    private ProductCategory productCategory;

    @OneToMany(mappedBy = "product", cascade = CascadeType.ALL, fetch = FetchType.LAZY)
    @ToString.Exclude
    private Set<ProductTranslation> translations = new HashSet<>();

    public Product(Integer productId, BigDecimal price, BigDecimal weight, ProductCategory productCategory) {
        this.productId = productId;
        this.price = price;
        this.weight = weight;
        this.productCategory = productCategory;
    }

    public void addTranslation(ProductTranslation translation) {
        translations.add(translation);
        translation.setProduct(this);
    }

    public void removeTranslation(ProductTranslation translation) {
        translations.remove(translation);
        translation.setProduct(null);
    }
}