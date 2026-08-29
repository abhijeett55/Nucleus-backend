package com.nucleus.authenticationservice;

import javax.sql.DataSource;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;

import com.zaxxer.hikari.HikariDataSource;

@SpringBootTest
class AuthenticationserviceApplicationTests {

    @Autowired
    private DataSource dataSource;

    @Test
    void checkDataSource() {

        System.out.println("=================================");

        System.out.println(
            "DataSource: " + dataSource.getClass().getName()
        );

        if (dataSource instanceof HikariDataSource hikari) {

            System.out.println(
                "Minimum idle: " + hikari.getMinimumIdle()
            );

            System.out.println(
                "Maximum pool size: " + hikari.getMaximumPoolSize()
            );

            System.out.println(
                "Connection timeout: " + hikari.getConnectionTimeout()
            );

            System.out.println(
                "Idle timeout: " + hikari.getIdleTimeout()
            );

            System.out.println(
                "Max lifetime: " + hikari.getMaxLifetime()
            );

            System.out.println(
                "Auto commit: " + hikari.isAutoCommit()
            );
        }

        System.out.println("=================================");
    }
}