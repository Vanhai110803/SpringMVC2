-- ============================================
-- Spring MVC Multilang Database Setup Script
-- ============================================

-- Tạo database nếu chưa tồn tại
CREATE DATABASE IF NOT EXISTS spring_i18n_db 
    CHARACTER SET utf8mb4 
    COLLATE utf8mb4_unicode_ci;

USE spring_i18n_db;

-- Xóa các bảng cũ nếu tồn tại (theo thứ tự foreign key)
DROP TABLE IF EXISTS ProductTranslation;
DROP TABLE IF EXISTS ProductCategoryTranslation;
DROP TABLE IF EXISTS Product;
DROP TABLE IF EXISTS ProductCategory;
DROP TABLE IF EXISTS Language;

-- ============================================
-- 1. Bảng Language - Lưu các ngôn ngữ hỗ trợ
-- ============================================
CREATE TABLE Language (
    LanguageID VARCHAR(2) PRIMARY KEY,
    Language VARCHAR(20) NOT NULL
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_unicode_ci;

-- ============================================
-- 2. Bảng ProductCategory - Danh mục sản phẩm
-- ============================================
CREATE TABLE ProductCategory (
    ProductCategoryID INT AUTO_INCREMENT PRIMARY KEY,
    CanBeShipped TINYINT(1) DEFAULT 1
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_unicode_ci;

-- ============================================
-- 3. Bảng Product - Thông tin sản phẩm
-- ============================================
CREATE TABLE Product (
    ProductID INT AUTO_INCREMENT PRIMARY KEY,
    Price DECIMAL(10,2) NOT NULL,
    Weight DECIMAL(4,2),
    ProductCategoryID INT,
    FOREIGN KEY (ProductCategoryID) REFERENCES ProductCategory(ProductCategoryID)
        ON DELETE SET NULL ON UPDATE CASCADE
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_unicode_ci;

-- ============================================
-- 4. Bảng ProductCategoryTranslation - Tên danh mục đã dịch
-- ============================================
CREATE TABLE ProductCategoryTranslation (
    ProductCategoryID INT NOT NULL,
    LanguageID VARCHAR(2) NOT NULL,
    CategoryName VARCHAR(100) NOT NULL,
    PRIMARY KEY (ProductCategoryID, LanguageID),
    FOREIGN KEY (ProductCategoryID) REFERENCES ProductCategory(ProductCategoryID)
        ON DELETE CASCADE ON UPDATE CASCADE,
    FOREIGN KEY (LanguageID) REFERENCES Language(LanguageID)
        ON DELETE CASCADE ON UPDATE CASCADE
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_unicode_ci;

-- ============================================
-- 5. Bảng ProductTranslation - Tên sản phẩm đã dịch
-- ============================================
CREATE TABLE ProductTranslation (
    ProductID INT NOT NULL,
    LanguageID VARCHAR(2) NOT NULL,
    ProductName VARCHAR(100) NOT NULL,
    ProductDescription VARCHAR(100),
    PRIMARY KEY (ProductID, LanguageID),
    FOREIGN KEY (ProductID) REFERENCES Product(ProductID)
        ON DELETE CASCADE ON UPDATE CASCADE,
    FOREIGN KEY (LanguageID) REFERENCES Language(LanguageID)
        ON DELETE CASCADE ON UPDATE CASCADE
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_unicode_ci;

-- ============================================
-- INSERT SAMPLE DATA
-- ============================================

-- Insert Languages
INSERT INTO Language (LanguageID, Language) VALUES
('en', 'English'),
('vi', 'Tiếng Việt');

-- Insert Product Categories
INSERT INTO ProductCategory (ProductCategoryID, CanBeShipped) VALUES
(1, 1),  -- Electronics
(2, 1),  -- Books
(3, 0);  -- Software

-- Insert Category Translations (English)
INSERT INTO ProductCategoryTranslation (ProductCategoryID, LanguageID, CategoryName) VALUES
(1, 'en', 'Electronics'),
(2, 'en', 'Books'),
(3, 'en', 'Software');

-- Insert Category Translations (Vietnamese)
INSERT INTO ProductCategoryTranslation (ProductCategoryID, LanguageID, CategoryName) VALUES
(1, 'vi', 'Điện Tử'),
(2, 'vi', 'Sách'),
(3, 'vi', 'Phần Mềm');

-- Insert Products
INSERT INTO Product (ProductID, Price, Weight, ProductCategoryID) VALUES
(1, 999.99, 1.50, 1),   -- Laptop
(2, 699.99, 0.80, 1),   -- Smartphone
(3, 29.99, 0.50, 2),    -- Programming Book
(4, 49.99, NULL, 3),    -- Software License
(5, 1299.99, 2.00, 1);  -- Desktop PC

-- Insert Product Translations (English)
INSERT INTO ProductTranslation (ProductID, LanguageID, ProductName, ProductDescription) VALUES
(1, 'en', 'High-Performance Laptop', 'Intel i7, 16GB RAM, 512GB SSD'),
(2, 'en', 'Flagship Smartphone', '6.5 inch AMOLED, 128GB Storage'),
(3, 'en', 'Java Programming Guide', 'Complete guide for beginners'),
(4, 'en', 'Office Suite Pro', 'Word, Excel, PowerPoint included'),
(5, 'en', 'Gaming Desktop PC', 'RTX 4070, AMD Ryzen 7, 32GB RAM');

-- Insert Product Translations (Vietnamese)
INSERT INTO ProductTranslation (ProductID, LanguageID, ProductName, ProductDescription) VALUES
(1, 'vi', 'Laptop Hiệu Năng Cao', 'Intel i7, RAM 16GB, SSD 512GB'),
(2, 'vi', 'Điện Thoại Thông Minh Cao Cấp', 'Màn hình AMOLED 6.5 inch, Bộ nhớ 128GB'),
(3, 'vi', 'Hướng Dẫn Lập Trình Java', 'Sách hướng dẫn đầy đủ cho người mới'),
(4, 'vi', 'Bộ Office Chuyên Nghiệp', 'Bao gồm Word, Excel, PowerPoint'),
(5, 'vi', 'Máy Tính Chơi Game', 'RTX 4070, AMD Ryzen 7, RAM 32GB');

-- ============================================
-- Verify Data
-- ============================================
SELECT 'Languages:' as '';
SELECT * FROM Language;

SELECT 'Product Categories:' as '';
SELECT * FROM ProductCategory;

SELECT 'Category Translations:' as '';
SELECT * FROM ProductCategoryTranslation;

SELECT 'Products:' as '';
SELECT * FROM Product;

SELECT 'Product Translations:' as '';
SELECT * FROM ProductTranslation;

-- ============================================
-- Useful Queries
-- ============================================

-- Query sản phẩm theo ngôn ngữ (English)
SELECT 
    p.ProductID,
    pt.ProductName,
    pt.ProductDescription,
    p.Price,
    p.Weight,
    pct.CategoryName
FROM Product p
LEFT JOIN ProductTranslation pt ON p.ProductID = pt.ProductID AND pt.LanguageID = 'en'
LEFT JOIN ProductCategory pc ON p.ProductCategoryID = pc.ProductCategoryID
LEFT JOIN ProductCategoryTranslation pct ON pc.ProductCategoryID = pct.ProductCategoryID AND pct.LanguageID = 'en';

-- Query sản phẩm theo ngôn ngữ (Vietnamese)
SELECT 
    p.ProductID,
    pt.ProductName,
    pt.ProductDescription,
    p.Price,
    p.Weight,
    pct.CategoryName
FROM Product p
LEFT JOIN ProductTranslation pt ON p.ProductID = pt.ProductID AND pt.LanguageID = 'vi'
LEFT JOIN ProductCategory pc ON p.ProductCategoryID = pc.ProductCategoryID
LEFT JOIN ProductCategoryTranslation pct ON pc.ProductCategoryID = pct.ProductCategoryID AND pct.LanguageID = 'vi';
