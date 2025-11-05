package com.example.multilang.repository;

import com.example.multilang.entity.ProductTranslation;
import com.example.multilang.entity.ProductTranslationId;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface ProductTranslationRepository extends JpaRepository<ProductTranslation, ProductTranslationId> {

    @Query("SELECT pt FROM ProductTranslation pt WHERE pt.language.languageId = :languageId")
    List<ProductTranslation> findByLanguageId(@Param("languageId") String languageId);

    @Query("SELECT pt FROM ProductTranslation pt WHERE pt.product.productId = :productId AND pt.language.languageId = :languageId")
    ProductTranslation findByProductIdAndLanguageId(@Param("productId") Integer productId, @Param("languageId") String languageId);
}