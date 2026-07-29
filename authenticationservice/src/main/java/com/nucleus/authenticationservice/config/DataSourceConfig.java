// package com.nucleus.authenticationservice.config;

// import org.springframework.beans.factory.annotation.Value;
// import org.springframework.context.annotation.Bean;
// import org.springframework.context.annotation.Configuration;

// import com.zaxxer.hikari.HikariConfig;
// import com.zaxxer.hikari.HikariDataSource;
// import javax.sql.*;

// @Configuration
// public class DataSourceConfig {

//     @Value("{$DB_URL}")
//     private String dbUrl;
//     @Value("{DB_USERNAME}")
//     private String dbUsername;
//     @Value("{DB_PASSWORD}")
//     private String dbPassword;

//     @Bean
//     public DataSource dataSource() {
//         HikariConfig config = new HikariConfig();
//         config.setJdbcUrl(dbUrl);
//         config.setUsername(dbUsername);
//         config.setPassword(dbPassword);
//         config.setMaximumPoolSize(10);
//         config.setMinimumIdle(2);
//         config.setConnectionTimeout(30000);
//         config.setIdleTimeout(600000);
//         return new HikariDataSource();
//     }

// }