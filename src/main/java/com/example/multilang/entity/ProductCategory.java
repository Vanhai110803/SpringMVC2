package com.example.multilang.entity;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.ToString;

import jakarta.persistence.*;
import java.util.HashSet;
import java.util.Set;

@Entity
@Table(name = "ProductCategory")
@Data
@NoArgsConstructor
@AllArgsConstructor
public class ProductCategory {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "ProductCategoryID")
    private Integer productCategoryId;

    @Column(name = "CanBeShipped")
    private Boolean canBeShipped;

    @OneToMany(mappedBy = "productCategory", cascade = CascadeType.ALL, fetch = FetchType.LAZY)
    @ToString.Exclude
    private Set<ProductCategoryTranslation> translations = new HashSet<>();

    @OneToMany(mappedBy = "productCategory", fetch = FetchType.LAZY)
    @ToString.Exclude
    private Set<Product> products = new HashSet<>();

    public ProductCategory(Integer productCategoryId, Boolean canBeShipped) {
        this.productCategoryId = productCategoryId;
        this.canBeShipped = canBeShipped;
    }

    public void addTranslation(ProductCategoryTranslation translation) {
        translations.add(translation);
        translation.setProductCategory(this);
    }

    public void removeTranslation(ProductCategoryTranslation translation) {
        translations.remove(translation);
        translation.setProductCategory(null);
    }

    public void addProduct(Product product) {
        products.add(product);
        product.setProductCategory(this);
    }

    public void removeProduct(Product product) {
        products.remove(product);
        product.setProductCategory(null);
    }
}