package com.example.multilang.config;

import com.zaxxer.hikari.HikariConfig;
import com.zaxxer.hikari.HikariDataSource;
import jakarta.persistence.EntityManagerFactory;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.ComponentScan;
import org.springframework.context.annotation.Configuration;
import org.springframework.context.annotation.EnableAspectJAutoProxy;
import org.springframework.data.jpa.repository.config.EnableJpaRepositories;
import org.springframework.orm.jpa.JpaTransactionManager;
import org.springframework.orm.jpa.LocalContainerEntityManagerFactoryBean;
import org.springframework.orm.jpa.vendor.HibernateJpaVendorAdapter;
import org.springframework.transaction.PlatformTransactionManager;
import org.springframework.transaction.annotation.EnableTransactionManagement;

import javax.sql.DataSource;
import java.util.Properties;

/**
 * Root Configuration Class
 * Cấu hình cho tầng Data và Business (Repository, Service, Database)
 * Không sử dụng XML - Pure Java Configuration
 */
@Configuration
@EnableTransactionManagement
@EnableAspectJAutoProxy
@EnableJpaRepositories(basePackages = "com.example.multilang.repository")
@ComponentScan(basePackages = {"com.example.multilang.service", "com.example.multilang.aspect"})
public class RootConfig {

    /**
     * Cấu hình DataSource với HikariCP Connection Pool
     * HikariCP là connection pool nhanh và hiệu quả nhất
     */
    @Bean
    public DataSource dataSource() {
        HikariConfig config = new HikariConfig();

        // Database connection details
        config.setJdbcUrl("jdbc:mysql://localhost:3306/spring_mvc_multilang?useSSL=false&serverTimezone=UTC&allowPublicKeyRetrieval=true");
        config.setUsername("root");
        config.setPassword(""); // Thay đổi password của bạn ở đây
        config.setDriverClassName("com.mysql.cj.jdbc.Driver");

        // Connection pool settings
        config.setMaximumPoolSize(10);
        config.setMinimumIdle(5);
        config.setConnectionTimeout(30000);
        config.setIdleTimeout(600000);
        config.setMaxLifetime(1800000);
        config.setAutoCommit(false);

        // Performance settings
        config.addDataSourceProperty("cachePrepStmts", "true");
        config.addDataSourceProperty("prepStmtCacheSize", "250");
        config.addDataSourceProperty("prepStmtCacheSqlLimit", "2048");

        return new HikariDataSource(config);
    }

    /**
     * Cấu hình EntityManagerFactory
     * Quản lý JPA entities và persistence context
     */
    @Bean
    public LocalContainerEntityManagerFactoryBean entityManagerFactory(DataSource dataSource) {
        LocalContainerEntityManagerFactoryBean em = new LocalContainerEntityManagerFactoryBean();
        em.setDataSource(dataSource);

        // Scan package chứa entities
        em.setPackagesToScan("com.example.multilang.entity");

        // Sử dụng Hibernate làm JPA implementation
        HibernateJpaVendorAdapter vendorAdapter = new HibernateJpaVendorAdapter();
        vendorAdapter.setShowSql(true);
        vendorAdapter.setGenerateDdl(false);
        em.setJpaVendorAdapter(vendorAdapter);

        // Hibernate properties
        em.setJpaProperties(hibernateProperties());

        return em;
    }

    /**
     * Cấu hình các properties cho Hibernate
     */
    private Properties hibernateProperties() {
        Properties properties = new Properties();

        // Dialect cho MySQL 8
        properties.setProperty("hibernate.dialect", "org.hibernate.dialect.MySQL8Dialect");

        // Show SQL queries trong console
        properties.setProperty("hibernate.show_sql", "true");
        properties.setProperty("hibernate.format_sql", "true");
        properties.setProperty("hibernate.use_sql_comments", "true");

        // DDL auto (update, create, create-drop, validate, none)
        // Sử dụng "update" cho development, "validate" cho production
        // properties.setProperty("hibernate.hbm2ddl.auto", "update");
        properties.setProperty("hibernate.hbm2ddl.auto", "validate");

        // Performance settings
        properties.setProperty("hibernate.jdbc.batch_size", "20");
        properties.setProperty("hibernate.order_inserts", "true");
        properties.setProperty("hibernate.order_updates", "true");
        properties.setProperty("hibernate.jdbc.batch_versioned_data", "true");

        // Connection pool settings
        properties.setProperty("hibernate.connection.provider_disables_autocommit", "true");

        // Second level cache (optional)
        // properties.setProperty("hibernate.cache.use_second_level_cache", "true");
        // properties.setProperty("hibernate.cache.region.factory_class", "org.hibernate.cache.jcache.JCacheRegionFactory");

        return properties;
    }

    /**
     * Cấu hình Transaction Manager
     * Quản lý transactions cho JPA
     */
    @Bean
    public PlatformTransactionManager transactionManager(EntityManagerFactory entityManagerFactory) {
        JpaTransactionManager transactionManager = new JpaTransactionManager();
        transactionManager.setEntityManagerFactory(entityManagerFactory);
        return transactionManager;
    }
}