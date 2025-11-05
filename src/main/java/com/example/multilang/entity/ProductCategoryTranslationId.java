package com.example.multilang.entity;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import jakarta.persistence.*;
import java.io.Serializable;
import java.util.Objects;

@Embeddable
@Data
@NoArgsConstructor
@AllArgsConstructor
public class ProductCategoryTranslationId implements Serializable {

    private static final long serialVersionUID = 1L;

    @Column(name = "ProductCategoryID")
    private Integer productCategoryId;

    @Column(name = "LanguageID", length = 2)
    private String languageId;

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;

        ProductCategoryTranslationId that = (ProductCategoryTranslationId) o;

        return Objects.equals(productCategoryId, that.productCategoryId) &&
                Objects.equals(languageId, that.languageId);
    }

    @Override
    public int hashCode() {
        return Objects.hash(productCategoryId, languageId);
    }

    @Override
    public String toString() {
        return "ProductCategoryTranslationId{" +
                "productCategoryId=" + productCategoryId +
                ", languageId='" + languageId + '\'' +
                '}';
    }
}