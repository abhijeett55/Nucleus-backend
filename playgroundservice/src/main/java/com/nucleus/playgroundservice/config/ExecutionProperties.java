package com.nucleus.playgroundservice.config;

import lombok.Data;
import org.springframework.boot.context.properties.ConfigurationProperties;
import org.springframework.context.annotation.Configuration;

@Data
@Configuration
@ConfigurationProperties(prefix = "nucleus.execution")
public class ExecutionProperties {
    private String engine = "piston";
    private int defaultTimeoutMs = 5000;
    private int maxTimeoutMs = 15000;
    private int defaultMemoryLimitMb = 256;
    private PistonProperties piston = new PistonProperties();
    private Judge0Properties judge0 = new Judge0Properties();

    @Data
    public static class PistonProperties {
        private String apiUrl = "https://emkc.org/api/v2/piston";
    }

    @Data
    public static class Judge0Properties {
        private String apiUrl = "https://judge0-ce.p.rapidapi.com";
        private String apiKey = "";
    }
}