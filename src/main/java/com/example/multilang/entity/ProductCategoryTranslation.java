package com.example.multilang.entity;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.ToString;

import jakarta.persistence.*;

/**
 * ProductCategoryTranslation Entity
 * Đại diện cho bảng ProductCategoryTranslation trong database
 * Lưu trữ tên danh mục đã dịch cho từng ngôn ngữ
 *
 * Example records:
 * - (CategoryID=1, LanguageID="en", CategoryName="Electronics")
 * - (CategoryID=1, LanguageID="vi", CategoryName="Điện Tử")
 */
@Entity
@Table(name = "ProductCategoryTranslation")
@Data
@NoArgsConstructor
@AllArgsConstructor
public class ProductCategoryTranslation {

    /**
     * Composite Primary Key
     * Sử dụng @EmbeddedId với ProductCategoryTranslationId class
     */
    @EmbeddedId
    private ProductCategoryTranslationId id;

    /**
     * Many-to-One relationship với ProductCategory
     * @MapsId("productCategoryId") → map đến productCategoryId trong composite key
     * Đây là phần của composite key và cũng là foreign key
     */
    @ManyToOne(fetch = FetchType.LAZY)
    @MapsId("productCategoryId")
    @JoinColumn(name = "ProductCategoryID")
    @ToString.Exclude // Tránh infinite loop
    private ProductCategory productCategory;

    /**
     * Many-to-One relationship với Language
     * @MapsId("languageId") → map đến languageId trong composite key
     * Đây là phần của composite key và cũng là foreign key
     */
    @ManyToOne(fetch = FetchType.LAZY)
    @MapsId("languageId")
    @JoinColumn(name = "LanguageID")
    @ToString.Exclude // Tránh infinite loop
    private Language language;

    /**
     * Tên danh mục đã dịch
     * Không null, max length 100
     * Example: "Electronics", "Điện Tử", "電子機器"
     */
    @Column(name = "CategoryName", length = 100, nullable = false)
    private String categoryName;

    /**
     * Constructor để tạo translation mới
     * Tự động tạo composite key từ category và language
     */
    public ProductCategoryTranslation(ProductCategory productCategory, Language language, String categoryName) {
        this.productCategory = productCategory;
        this.language = language;
        this.categoryName = categoryName;
        this.id = new ProductCategoryTranslationId(
                productCategory.getProductCategoryId(),
                language.getLanguageId()
        );
    }

    /**
     * Constructor với ID đã có sẵn
     */
    public ProductCategoryTranslation(ProductCategoryTranslationId id, String categoryName) {
        this.id = id;
        this.categoryName = categoryName;
    }
}