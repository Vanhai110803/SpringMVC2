package com.example.multilang.repository;

import com.example.multilang.entity.ProductCategoryTranslation;
import com.example.multilang.entity.ProductCategoryTranslationId;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface ProductCategoryTranslationRepository extends JpaRepository<ProductCategoryTranslation, ProductCategoryTranslationId> {

    @Query("SELECT pct FROM ProductCategoryTranslation pct WHERE pct.language.languageId = :languageId")
    List<ProductCategoryTranslation> findByLanguageId(@Param("languageId") String languageId);

    @Query("SELECT pct FROM ProductCategoryTranslation pct WHERE pct.productCategory.productCategoryId = :categoryId AND pct.language.languageId = :languageId")
    ProductCategoryTranslation findByCategoryIdAndLanguageId(@Param("categoryId") Integer categoryId, @Param("languageId") String languageId);
}