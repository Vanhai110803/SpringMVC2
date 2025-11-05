package com.example.multilang.service;

import com.example.multilang.dto.ProductDTO;
import java.util.List;

public interface ProductService {
    List<ProductDTO> getTranslatedProducts(String languageId);
    ProductDTO getProductDetail(Long productId, String languageId);
}