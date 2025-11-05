# 🌐 Spring MVC Multilingual Product Management System

[![Java](https://img.shields.io/badge/Java-20-orange.svg)](https://www.oracle.com/java/)
[![Spring](https://img.shields.io/badge/Spring-6.0.13-green.svg)](https://spring.io/)
[![Hibernate](https://img.shields.io/badge/Hibernate-6.2.13-blue.svg)](https://hibernate.org/)
[![License](https://img.shields.io/badge/License-MIT-yellow.svg)](LICENSE)

> A modern, enterprise-grade product management system built with **Spring MVC 6**, featuring **seamless multilingual support** (EN/VI/JP), **AOP-based logging**, and a **responsive UI** powered by Tailwind CSS.

---

## 📋 Table of Contents

- [Features](#-features)
- [Tech Stack](#-tech-stack)
- [Architecture](#-architecture)
- [Prerequisites](#-prerequisites)
- [Installation](#-installation)
- [Database Setup](#-database-setup)
- [Configuration](#-configuration)
- [Running the Application](#-running-the-application)
- [Usage](#-usage)
- [Project Structure](#-project-structure)
- [API Endpoints](#-api-endpoints)
- [Internationalization](#-internationalization)
- [AOP Features](#-aop-features)
- [Contributing](#-contributing)
- [License](#-license)

---

## ✨ Features

### 🌍 **Multilingual Support (i18n)**

- **3 Languages**: English 🇬🇧, Tiếng Việt 🇻🇳, 日本語 🇯🇵
- Dynamic language switching via dropdown
- Database-driven translations for products and categories
- Resource bundle support for UI labels

### 🎨 **Modern UI/UX**

- **Responsive Design**: Mobile-first approach with Tailwind CSS
- Fixed navigation header with language selector
- Card-based product grid layout
- Smooth transitions and hover effects
- Professional footer with quick links

### 📦 **Product Management**

- Browse products with translated names and descriptions
- View detailed product information
- Category-based organization
- Price and weight display with localized formatting

### 🔧 **Advanced AOP Features**

- **Logging Aspect**: Automatic method execution logging
- **Performance Monitoring**: Execution time tracking
- **Exception Handling**: Centralized error management
- **Transaction Management**: Declarative transaction support
- **Custom Annotations**: `@NoLogging`, `@TrackExecutionTime`

### 🛡️ **Filters**

- Request logging filter
- Performance monitoring filter
- Authentication filter (ready for implementation)

---

## 🛠 Tech Stack

### **Backend**

- **Java 20** - Modern Java features
- **Spring Framework 6.0.13** - Core, MVC, ORM, AOP
- **Spring Data JPA 3.1.5** - Data access layer
- **Hibernate 6.2.13** - ORM with Jakarta Persistence
- **MySQL 8.x** - Database
- **Maven 3.x** - Build tool

### **Frontend**

- **JSP/JSTL** - Server-side rendering
- **Tailwind CSS 3.x** - Utility-first CSS framework
- **Google Fonts (Inter)** - Typography
- **SVG Icons** - Scalable vector graphics

### **Server**

- **Apache Tomcat 10.x** - Servlet Container
- **Jakarta EE 10** - Enterprise specifications

---

## 🏗 Architecture

```
┌─────────────────────────────────────────────────────────────┐
│                      Presentation Layer                      │
│                  (JSP/JSTL + Tailwind CSS)                   │
└────────────────────────┬────────────────────────────────────┘
                         │
┌────────────────────────▼────────────────────────────────────┐
│                     Controller Layer                         │
│        (ProductController, HomeController)                   │
└────────────────────────┬────────────────────────────────────┘
                         │
┌────────────────────────▼────────────────────────────────────┐
│                      Service Layer                           │
│     (ProductService, LanguageService + AOP Aspects)          │
└────────────────────────┬────────────────────────────────────┘
                         │
┌────────────────────────▼────────────────────────────────────┐
│                    Repository Layer                          │
│            (Spring Data JPA Repositories)                    │
└────────────────────────┬────────────────────────────────────┘
                         │
┌────────────────────────▼────────────────────────────────────┐
│                     Database Layer                           │
│     (MySQL - spring_i18n_db with UTF-8 support)             │
└─────────────────────────────────────────────────────────────┘
```

**AOP Cross-Cutting Concerns:**

- 🪵 **Logging Aspect**: Method entry/exit logging
- ⚡ **Performance Aspect**: Execution time tracking
- 🛡️ **Exception Aspect**: Global exception handling
- 💾 **Transaction Aspect**: Transaction boundary management

---

## 📋 Prerequisites

Before you begin, ensure you have the following installed:

- ☕ **JDK 20 or higher**

  ```bash
  java -version
  # Should show: java version "20" or higher
  ```

- 🏗️ **Apache Maven 3.6+**

  ```bash
  mvn -version
  ```

- 🐬 **MySQL 8.0+**

  ```bash
  mysql --version
  ```

- 🐱 **Apache Tomcat 10.1+**

  - Download from [tomcat.apache.org](https://tomcat.apache.org/download-10.cgi)
  - Extract to a directory (e.g., `C:\apache-tomcat-10.1.x`)

- 🎨 **IDE (Optional but Recommended)**
  - IntelliJ IDEA Ultimate / Community
  - Eclipse IDE for Enterprise Java
  - VS Code with Java extensions

---

## 🚀 Installation

### 1️⃣ **Clone the Repository**

```bash
git clone https://github.com/ladailoc/spring-mvc-multilang.git
cd spring-mvc-multilang
```

### 2️⃣ **Database Setup**

#### Create Database

```bash
mysql -u root -p
```

```sql
CREATE DATABASE IF NOT EXISTS spring_i18n_db
    CHARACTER SET utf8mb4
    COLLATE utf8mb4_unicode_ci;
```

#### Run Setup Script

```bash
mysql -u root -p spring_i18n_db < database_setup.sql
```

The script will create:

- ✅ `Language` table (EN, VI, JP)
- ✅ `ProductCategory` table with translations
- ✅ `Product` table with sample data
- ✅ `ProductTranslation` table (multilingual product info)
- ✅ `ProductCategoryTranslation` table

### 3️⃣ **Configure Database Connection**

Edit `src/main/java/com/example/multilang/config/RootConfig.java`:

```java
@Bean
public DataSource dataSource() {
    DriverManagerDataSource dataSource = new DriverManagerDataSource();
    dataSource.setDriverClassName("com.mysql.cj.jdbc.Driver");
    dataSource.setUrl("jdbc:mysql://localhost:3306/spring_i18n_db?useUnicode=true&characterEncoding=UTF-8");
    dataSource.setUsername("root");        // ⚠️ Change this
    dataSource.setPassword("your_password"); // ⚠️ Change this
    return dataSource;
}
```

### 4️⃣ **Build the Project**

```bash
mvn clean install
```

This will:

- Download all dependencies
- Compile Java sources
- Run tests (if any)
- Package into `spring_mvc_multilang_me.war`

---

## ⚙️ Configuration

### **Application Configuration**

The application uses **Java-based configuration** (no `web.xml` or `applicationContext.xml`):

- **`AppInitializer.java`**: WebApplicationInitializer (replaces web.xml)
- **`RootConfig.java`**: Root application context (JPA, DataSource, i18n)
- **`WebConfig.java`**: Web MVC configuration (ViewResolver, Resources, i18n)

### **i18n Configuration**

Message files located in `src/main/resources/`:

- `messages_en.properties` (English)
- `messages_vi.properties` (Tiếng Việt)
- `messages_jp.properties` (日本語)

### **AOP Configuration**

Aspects are automatically enabled via `@EnableAspectJAutoProxy` in `RootConfig.java`:

- `LoggingAspect.java`
- `PerformanceAspect.java`
- `ExceptionHandlingAspect.java`
- `TransactionAspect.java`
- `CustomAnnotationAspect.java`

---

## 🏃 Running the Application

### **Option 1: Tomcat from IDE (Recommended)**

#### IntelliJ IDEA:

1. Go to **Run → Edit Configurations**
2. Click **+** → **Tomcat Server → Local**
3. Set Tomcat Home to your Tomcat installation directory
4. In **Deployment** tab, click **+** → **Artifact** → Select `spring_mvc_multilang_me:war exploded`
5. Set **Application context** to `/` or `/spring_mvc_multilang_me`
6. Click **Apply** → **OK** → **Run**

#### Eclipse:

1. Right-click project → **Run As → Run on Server**
2. Select **Tomcat 10.x Server**
3. Click **Finish**

### **Option 2: Manual Deployment**

1. Copy `target/spring_mvc_multilang_me.war` to Tomcat's `webapps/` directory
2. Start Tomcat:

   ```bash
   # Windows
   cd C:\apache-tomcat-10.1.x\bin
   startup.bat

   # Linux/Mac
   cd /path/to/tomcat/bin
   ./startup.sh
   ```

3. Access: `http://localhost:8080/spring_mvc_multilang_me`

### **Default Access**

- **URL**: `http://localhost:8080/spring_mvc_multilang_me`
- **Home**: Redirects to `/products`

---

## 🎯 Usage

### **Available Pages**

| Page                  | URL                     | Description                           |
| --------------------- | ----------------------- | ------------------------------------- |
| 🏠 **Home**           | `/`                     | Redirects to Products page            |
| 📦 **Products**       | `/products`             | Browse all products with translations |
| 🔍 **Product Detail** | `/products/detail/{id}` | View detailed product information     |
| ℹ️ **About**          | `/about`                | Company information and tech stack    |
| 📧 **Contact**        | `/contact`              | Contact form and information          |

### **Language Switching**

Use the language dropdown in the navbar or append `?lang=` parameter:

```
/products?lang=en  # English
/products?lang=vi  # Tiếng Việt
/products?lang=jp  # 日本語
```

### **Sample Data**

The database comes pre-populated with:

- ✅ 10 products (smartphones, laptops, headphones, etc.)
- ✅ 3 categories (Electronics, Fashion, Home & Garden)
- ✅ All translations in EN/VI/JP

---

## 📁 Project Structure

```
spring_mvc_multilang_me/
├── src/main/
│   ├── java/com/example/multilang/
│   │   ├── annotation/          # Custom annotations
│   │   │   ├── NoLogging.java
│   │   │   └── TrackExecutionTime.java
│   │   ├── aspect/              # AOP aspects
│   │   │   ├── LoggingAspect.java
│   │   │   ├── PerformanceAspect.java
│   │   │   ├── ExceptionHandlingAspect.java
│   │   │   ├── TransactionAspect.java
│   │   │   └── CustomAnnotationAspect.java
│   │   ├── config/              # Java-based configuration
│   │   │   ├── AppInitializer.java
│   │   │   ├── RootConfig.java
│   │   │   └── WebConfig.java
│   │   ├── controller/          # MVC controllers
│   │   │   ├── HomeController.java
│   │   │   └── ProductController.java
│   │   ├── dto/                 # Data Transfer Objects
│   │   │   └── ProductDTO.java
│   │   ├── entity/              # JPA entities
│   │   │   ├── Language.java
│   │   │   ├── Product.java
│   │   │   ├── ProductCategory.java
│   │   │   ├── ProductTranslation.java
│   │   │   └── [Composite IDs...]
│   │   ├── filter/              # Servlet filters
│   │   │   ├── RequestLoggingFilter.java
│   │   │   ├── PerformanceMonitoringFilter.java
│   │   │   └── AuthenticationFilter.java
│   │   ├── repository/          # Spring Data JPA repos
│   │   │   ├── ProductRepository.java
│   │   │   ├── LanguageRepository.java
│   │   │   └── [Translation repos...]
│   │   └── service/             # Business logic
│   │       ├── ProductService.java
│   │       ├── ProductServiceImpl.java
│   │       ├── LanguageService.java
│   │       └── LanguageServiceImpl.java
│   ├── resources/
│   │   ├── messages_en.properties   # English i18n
│   │   ├── messages_vi.properties   # Vietnamese i18n
│   │   └── messages_jp.properties   # Japanese i18n
│   └── webapp/
│       ├── WEB-INF/
│       │   └── views/           # JSP views
│       │       ├── _header.jsp  # Reusable header
│       │       ├── _footer.jsp  # Reusable footer
│       │       ├── products.jsp
│       │       ├── product-detail.jsp
│       │       ├── about.jsp
│       │       └── contact.jsp
│       └── resources/
│           ├── css/             # Custom CSS
│           └── js/              # Custom JavaScript
├── database_setup.sql           # Database schema + sample data
├── pom.xml                      # Maven configuration
└── README.md                    # This file
```

---

## 🌐 API Endpoints

| Method | Endpoint                | Description                       | Parameters            |
| ------ | ----------------------- | --------------------------------- | --------------------- |
| `GET`  | `/`                     | Home page (redirects to products) | -                     |
| `GET`  | `/products`             | List all products                 | `?lang=en\|vi\|jp`    |
| `GET`  | `/products/detail/{id}` | Product detail page               | `id` (path), `?lang=` |
| `GET`  | `/about`                | About page                        | `?lang=en\|vi\|jp`    |
| `GET`  | `/contact`              | Contact page                      | `?lang=en\|vi\|jp`    |

### **Response Format**

All pages return rendered HTML (JSP). Data is passed via Spring Model attributes:

```java
model.addAttribute("products", productList);
model.addAttribute("languages", languageList);
model.addAttribute("currentLang", "en");
```

---

## 🌍 Internationalization (i18n)

### **How It Works**

1. **Spring i18n Configuration** (`WebConfig.java`):

   ```java
   @Bean
   public MessageSource messageSource() {
       ReloadableResourceBundleMessageSource messageSource =
           new ReloadableResourceBundleMessageSource();
       messageSource.setBasename("classpath:messages");
       messageSource.setDefaultEncoding("UTF-8");
       return messageSource;
   }
   ```

2. **Database-Driven Translations**:

   - Product names and descriptions stored in `ProductTranslation` table
   - Category names in `ProductCategoryTranslation` table
   - Join queries fetch data based on `languageId`

3. **JSP Usage**:

   ```jsp
   <%@ taglib uri="http://java.sun.com/jsp/jstl/fmt" prefix="fmt" %>

   <fmt:message key="navbar.products"/>
   <fmt:message key="product.price.label"/>
   ```

### **Adding a New Language**

1. **Add to database**:

   ```sql
   INSERT INTO Language (LanguageID, Language)
   VALUES ('fr', 'Français');
   ```

2. **Create properties file**:

   ```bash
   cp messages_en.properties messages_fr.properties
   ```

3. **Translate content** in `messages_fr.properties`

4. **Add product translations**:
   ```sql
   INSERT INTO ProductTranslation
   (ProductID, LanguageID, ProductName, ProductDescription)
   VALUES (1, 'fr', 'Nom du produit', 'Description...');
   ```

---

## 🔧 AOP Features

### **1. Logging Aspect**

Automatically logs method entry and exit:

```java
@Aspect
@Component
public class LoggingAspect {
    @Before("execution(* com.example.multilang.service.*.*(..))")
    public void logMethodEntry(JoinPoint joinPoint) {
        logger.info("Entering: {}", joinPoint.getSignature());
    }
}
```

**Exclude from logging**:

```java
@NoLogging
public void sensitiveMethod() { ... }
```

### **2. Performance Tracking**

Measures execution time:

```java
@TrackExecutionTime
public List<Product> getAllProducts() {
    // Execution time will be logged automatically
}
```

### **3. Exception Handling**

Centralized exception management:

```java
@AfterThrowing(
    pointcut = "execution(* com.example.multilang.service.*.*(..))",
    throwing = "ex"
)
public void handleException(JoinPoint joinPoint, Exception ex) {
    logger.error("Exception in {}: {}",
        joinPoint.getSignature(), ex.getMessage());
}
```

### **4. Transaction Management**

Declarative transaction boundaries:

```java
@Around("@annotation(org.springframework.transaction.annotation.Transactional)")
public Object manageTransaction(ProceedingJoinPoint pjp) throws Throwable {
    // Transaction logic
}
```

---

## 🎨 UI/UX Highlights

### **Design Principles**

- ✅ **Mobile-First**: Responsive grid (1/2/3 columns)
- ✅ **Accessibility**: Semantic HTML, proper contrast ratios
- ✅ **Performance**: Minimal JavaScript, CSS utility classes
- ✅ **Consistency**: Reusable header/footer components

### **Color Palette**

- **Primary**: Emerald (400-700) - CTAs, links
- **Neutral**: Slate (800-900) - Header, footer
- **Background**: Gray-50 - Page background
- **Text**: Gray (600/700/900) - Typography hierarchy

### **Typography**

- **Font**: Inter (Google Fonts)
- **Weights**: 300, 400, 500, 600, 700
- **Sizes**: Tailwind scale (text-sm to text-5xl)

---

## 🧪 Testing

### **Manual Testing Checklist**

- [ ] ✅ Load products page in EN/VI/JP
- [ ] ✅ Switch language via dropdown
- [ ] ✅ View product details
- [ ] ✅ Navigate to About page
- [ ] ✅ Submit contact form
- [ ] ✅ Test on mobile device/responsive mode
- [ ] ✅ Check browser console for errors
- [ ] ✅ Verify database queries in logs

### **Unit Testing (Coming Soon)**

```bash
mvn test
```

---

## 🤝 Contributing

Contributions are welcome! Please follow these steps:

1. **Fork the repository**
2. **Create a feature branch**:
   ```bash
   git checkout -b feature/amazing-feature
   ```
3. **Commit your changes**:
   ```bash
   git commit -m "Add amazing feature"
   ```
4. **Push to the branch**:
   ```bash
   git push origin feature/amazing-feature
   ```
5. **Open a Pull Request**

### **Code Style**

- Follow Java naming conventions
- Use meaningful variable names
- Add JavaDoc comments for public methods
- Keep methods small and focused

---

## 📝 Documentation

Additional documentation available in the project:

- 📘 **[AOP_FILTER_GUIDE.md](AOP_FILTER_GUIDE.md)** - AOP and Filter implementation details
- 📗 **[CUSTOM_ANNOTATIONS_GUIDE.md](CUSTOM_ANNOTATIONS_GUIDE.md)** - Custom annotation usage
- 📙 **[ARCHITECTURE_DIAGRAM.md](ARCHITECTURE_DIAGRAM.md)** - System architecture
- 📕 **[TESTING_GUIDE.md](TESTING_GUIDE.md)** - Testing strategies
- 📄 **[TOM_TAT_TIENG_VIET.md](TOM_TAT_TIENG_VIET.md)** - Vietnamese summary

---

## 🐛 Troubleshooting

### **Port Already in Use**

```bash
# Windows
netstat -ano | findstr :8080
taskkill /PID <PID> /F

# Linux/Mac
lsof -i :8080
kill -9 <PID>
```

### **Database Connection Error**

- Verify MySQL is running: `sudo systemctl status mysql`
- Check credentials in `RootConfig.java`
- Ensure database exists: `SHOW DATABASES;`
- Check firewall: Allow port 3306

### **ClassNotFoundException**

- Run `mvn clean install`
- Verify JDK version: `java -version` (should be 20+)
- Check Tomcat lib folder for duplicate JARs

### **404 Page Not Found**

- Check application context in Tomcat configuration
- Verify WAR deployment: `ls $TOMCAT_HOME/webapps/`
- Check Tomcat logs: `$TOMCAT_HOME/logs/catalina.out`

---

## 📜 License

This project is licensed under the **MIT License** - see the [LICENSE](LICENSE) file for details.

---

## 👨‍💻 Author

**La Dai Loc**

- GitHub: [@ladailoc](https://github.com/ladailoc)
- Repository: [spring-mvc-multilang](https://github.com/ladailoc/spring-mvc-multilang)

---

## 🙏 Acknowledgments

- Spring Framework Team
- Hibernate ORM Team
- Tailwind CSS Team
- MySQL Community
- All contributors and users

---

## 📞 Support

If you encounter any issues or have questions:

1. 🐛 **Bug Reports**: [Open an issue](https://github.com/ladailoc/spring-mvc-multilang/issues)
2. 💬 **Discussions**: [GitHub Discussions](https://github.com/ladailoc/spring-mvc-multilang/discussions)
3. 📧 **Email**: info@example.com

---

<div align="center">

**⭐ Star this repository if you find it helpful! ⭐**

Made with ❤️ using Spring MVC & Tailwind CSS

</div>
