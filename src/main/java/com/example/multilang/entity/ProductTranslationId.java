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
public class ProductTranslationId implements Serializable {

    private static final long serialVersionUID = 1L;

    @Column(name = "ProductID")
    private Integer productId;

    @Column(name = "LanguageID", length = 2)
    private String languageId;

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;

        ProductTranslationId that = (ProductTranslationId) o;

        return Objects.equals(productId, that.productId) &&
                Objects.equals(languageId, that.languageId);
    }

    @Override
    public int hashCode() {
        return Objects.hash(productId, languageId);
    }

    @Override
    public String toString() {
        return "ProductTranslationId{" +
                "productId=" + productId +
                ", languageId='" + languageId + '\'' +
                '}';
    }
}
