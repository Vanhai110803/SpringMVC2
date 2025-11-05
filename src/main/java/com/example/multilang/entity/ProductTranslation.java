package com.example.multilang.entity;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.ToString;

import jakarta.persistence.*;

@Entity
@Table(name = "ProductTranslation")
@Data
@NoArgsConstructor
@AllArgsConstructor
public class ProductTranslation {

    @EmbeddedId
    private ProductTranslationId id;

    @ManyToOne(fetch = FetchType.LAZY)
    @MapsId("productId")
    @JoinColumn(name = "ProductID")
    @ToString.Exclude
    private Product product;

    @ManyToOne(fetch = FetchType.LAZY)
    @MapsId("languageId")
    @JoinColumn(name = "LanguageID")
    @ToString.Exclude
    private Language language;

    @Column(name = "ProductName", length = 100, nullable = false)
    private String productName;

    @Column(name = "ProductDescription", length = 100)
    private String productDescription;

    public ProductTranslation(Product product, Language language, String productName, String productDescription) {
        this.product = product;
        this.language = language;
        this.productName = productName;
        this.productDescription = productDescription;
        this.id = new ProductTranslationId(
                product.getProductId(),
                language.getLanguageId()
        );
    }

    public ProductTranslation(ProductTranslationId id, String productName, String productDescription) {
        this.id = id;
        this.productName = productName;
        this.productDescription = productDescription;
    }

    public ProductTranslation(Product product, Language language, String productName) {
        this(product, language, productName, null);
    }
}