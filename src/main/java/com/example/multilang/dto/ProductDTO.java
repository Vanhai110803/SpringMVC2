package com.example.multilang.dto;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.math.BigDecimal;

/**
 * DTO để truyền thông tin sản phẩm đã dịch sang View
 */
@Data
@NoArgsConstructor
@AllArgsConstructor
public class ProductDTO {
    private Integer productId;
    private String productName;
    private String productDescription;
    private BigDecimal price;
    private BigDecimal weight;
    private String categoryName;
}