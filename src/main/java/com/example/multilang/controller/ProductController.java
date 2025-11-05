package com.example.multilang.controller;

import com.example.multilang.dto.ProductDTO;
import com.example.multilang.entity.Language;
import com.example.multilang.service.LanguageService;
import com.example.multilang.service.ProductService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Locale;

@Controller
@RequestMapping("/products")
public class ProductController {

    private final ProductService productService;
    private final LanguageService languageService;

    @Autowired
    public ProductController(ProductService productService, LanguageService languageService) {
        this.productService = productService;
        this.languageService = languageService;
    }

    /**
     * ✅ Hiển thị danh sách sản phẩm theo ngôn ngữ hiện tại
     */
    @GetMapping
    public String listProducts(
            @RequestParam(value = "lang", required = false) String lang,
            Locale locale,
            Model model) {

        // Nếu người dùng chọn lang trên dropdown => ghi đè Locale hiện tại
        String languageId = (lang != null && !lang.isEmpty()) ? lang : locale.getLanguage();

        // Lấy danh sách sản phẩm đã dịch
        List<ProductDTO> products = productService.getTranslatedProducts(languageId);

        // Lấy danh sách các ngôn ngữ hỗ trợ
        List<Language> languages = languageService.getAllLanguages();

        // Đưa dữ liệu vào Model
        model.addAttribute("products", products);
        model.addAttribute("languages", languages);
        model.addAttribute("currentLang", languageId);

        return "products";
    }

    /**
     * ✅ Trang chi tiết sản phẩm
     * URL ví dụ: /products/detail/3?lang=vi
     */
    @GetMapping("/detail/{id}")
    public String productDetail(
            @PathVariable("id") Long productId,
            @RequestParam(value = "lang", required = false) String lang,
            Locale locale,
            Model model) {

        String languageId = (lang != null && !lang.isEmpty()) ? lang : locale.getLanguage();

        // Lấy chi tiết sản phẩm đã dịch
        ProductDTO product = productService.getProductDetail(productId, languageId);

        if (product == null) {
            model.addAttribute("error", "Product not found");
            return "error"; // bạn có thể tạo file error.jsp
        }

        // Lấy danh sách ngôn ngữ để dropdown vẫn hiển thị
        List<Language> languages = languageService.getAllLanguages();

        model.addAttribute("product", product);
        model.addAttribute("languages", languages);
        model.addAttribute("currentLang", languageId);

        return "product-detail";
    }

    /**
     * ✅ Trang chủ redirect
     */
//    @GetMapping("/")
//    public String home() {
//        return "redirect:/products";
//    }
}
