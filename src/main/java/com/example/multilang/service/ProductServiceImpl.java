package com.example.multilang.service;

import com.example.multilang.dto.ProductDTO;
import com.example.multilang.entity.ProductCategoryTranslation;
import com.example.multilang.entity.ProductTranslation;
import com.example.multilang.repository.ProductCategoryTranslationRepository;
import com.example.multilang.repository.ProductTranslationRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

@Service
@Transactional(readOnly = true)
public class ProductServiceImpl implements ProductService {

    private final ProductTranslationRepository productTranslationRepository;
    private final ProductCategoryTranslationRepository categoryTranslationRepository;

    @Autowired
    public ProductServiceImpl(
            ProductTranslationRepository productTranslationRepository,
            ProductCategoryTranslationRepository categoryTranslationRepository) {
        this.productTranslationRepository = productTranslationRepository;
        this.categoryTranslationRepository = categoryTranslationRepository;
    }

    @Override
    public List<ProductDTO> getTranslatedProducts(String languageId) {
        // Lấy tất cả translations của sản phẩm theo ngôn ngữ
        List<ProductTranslation> productTranslations =
                productTranslationRepository.findByLanguageId(languageId);

        // Lấy tất cả translations của category theo ngôn ngữ
        List<ProductCategoryTranslation> categoryTranslations =
                categoryTranslationRepository.findByLanguageId(languageId);

        // Tạo Map để tra cứu category name nhanh
        Map<Integer, String> categoryMap = categoryTranslations.stream()
                .collect(Collectors.toMap(
                        ct -> ct.getProductCategory().getProductCategoryId(),
                        ProductCategoryTranslation::getCategoryName
                ));

        // Chuyển đổi sang DTO
        List<ProductDTO> productDTOs = new ArrayList<>();
        for (ProductTranslation pt : productTranslations) {
            ProductDTO dto = new ProductDTO();
            dto.setProductId(pt.getProduct().getProductId());
            dto.setProductName(pt.getProductName());
            dto.setProductDescription(pt.getProductDescription());
            dto.setPrice(pt.getProduct().getPrice());
            dto.setWeight(pt.getProduct().getWeight());

            // Lấy tên category đã dịch
            if (pt.getProduct().getProductCategory() != null) {
                Integer categoryId = pt.getProduct().getProductCategory().getProductCategoryId();
                dto.setCategoryName(categoryMap.getOrDefault(categoryId, "N/A"));
            }

            productDTOs.add(dto);
        }

        return productDTOs;
    }

    @Override
    public ProductDTO getProductDetail(Long productId, String languageId) {
        // Lấy translation của sản phẩm theo ID và ngôn ngữ
        ProductTranslation productTranslation = 
                productTranslationRepository.findByProductIdAndLanguageId(productId.intValue(), languageId);
        
        if (productTranslation == null) {
            return null;
        }

        // Lấy translation của category
        ProductCategoryTranslation categoryTranslation = null;
        if (productTranslation.getProduct().getProductCategory() != null) {
            Integer categoryId = productTranslation.getProduct().getProductCategory().getProductCategoryId();
            categoryTranslation = categoryTranslationRepository
                    .findByCategoryIdAndLanguageId(categoryId, languageId);
        }

        // Tạo DTO
        ProductDTO dto = new ProductDTO();
        dto.setProductId(productTranslation.getProduct().getProductId());
        dto.setProductName(productTranslation.getProductName());
        dto.setProductDescription(productTranslation.getProductDescription());
        dto.setPrice(productTranslation.getProduct().getPrice());
        dto.setWeight(productTranslation.getProduct().getWeight());
        
        if (categoryTranslation != null) {
            dto.setCategoryName(categoryTranslation.getCategoryName());
        }

        return dto;
    }
}