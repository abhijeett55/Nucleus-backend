package com.nucleus.templateservice.seed;

import com.nucleus.templateservice.dto.*;
import com.nucleus.templateservice.service.*;
import lombok.RequiredArgsConstructor;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;

import java.util.Arrays;
import java.util.List;

@Component
@RequiredArgsConstructor
public class SeedDataLoader implements CommandLineRunner {

    private final TemplateService templateService;

    @Value("${app.seed.enabled:true}")
    private boolean seedEnabled;

    @Override
    public void run(String... args) throws Exception {
        if (seedEnabled) {
            List<TemplateDto> templates = getSeedData();
            templateService.seedTemplates(templates);
            System.out.println("Seed data loaded successfully!");
        }
    }

    private List<TemplateDto> getSeedData() {
        return Arrays.asList(
            new TemplateDto(null, "React (TS)", "CodeSandbox", "₱ 255.5k", 255500, "⚛️", List.of("Popular", "Frontend"), "#61dafb", null),
            new TemplateDto(null, "JavaScript", "CodeSandbox", "₱ 30.7k", 30700, "🟨", List.of("Popular"), "#f7df1e", null),
            new TemplateDto(null, "HTML + CSS", "CodeSandbox", "₱ 41.0k", 41000, "🌐", List.of("Popular", "Frontend"), "#e34f26", null),
            new TemplateDto(null, "Node HTTP Server", "CodeSandbox", "₱ 327.7k", 327700, "🟩", List.of("Server"), "#68a063", null),
            new TemplateDto(null, "Next.js", "CodeSandbox", "₱ 147.4k", 147400, "▲", List.of("Frontend"), "#000000", null),
            new TemplateDto(null, "AI Code Completion", "Codeium", "₱ 10.0k", 10000, "🤖", List.of("Popular"), "#6c5ce7", null),
            new TemplateDto(null, "Vue", "CodeSandbox", "₱ 46.0k", 46000, "🟩", List.of("Frontend"), "#42b883", null),
            new TemplateDto(null, "Angular", "CodeSandbox", "₱ 291.5k", 291500, "🔴", List.of("Frontend"), "#dd0031", null),
            new TemplateDto(null, "Docker", "CodeSandbox", "₱ 153.0k", 153000, "🐳", List.of("Workspace"), "#2496ed", null),
            new TemplateDto(null, "Python", "CodeSandbox", "₱ 189.8k", 189800, "🐍", List.of("Backend"), "#3776ab", null),
            new TemplateDto(null, "React", "CodeSandbox", "¥ 9.2M", 9200000, "⚛️", List.of("Popular", "Frontend"), "#61dafb", null),
            new TemplateDto(null, "Preact", "CodeSandbox", "¥ 20.0k", 20000, "⚡", List.of("Frontend"), "#673ab8", null),
            new TemplateDto(null, "Vite (TS)", "CodeSandbox", "¥ 13.4k", 13400, "⚡", List.of("Frontend"), "#646cff", null),
            new TemplateDto(null, "tailwindcss", "CodeSandbox", "¥ 7.9k", 7900, "🌊", List.of("Frontend"), "#38b2ac", null),
            new TemplateDto(null, "Node Express Server", "CodeSandbox", "₱ 18.7k", 18700, "🚀", List.of("Backend", "Server"), "#68a063", null),
            new TemplateDto(null, "Python Flask Server", "CodeSandbox", "₱ 9.4k", 9400, "🐍", List.of("Backend", "Server"), "#3776ab", null),
            new TemplateDto(null, "Ruby on Rails", "CodeSandbox", "₱ 2.3k", 2300, "💎", List.of("Backend"), "#cc0000", null),
            new TemplateDto(null, "Rust & Poem REST Server", "CodeSandbox", "₱ 1.8k", 1800, "🦀", List.of("Server"), "#dea584", null),
            new TemplateDto(null, "SvelteKit", "CodeSandbox", "₱ 8.5k", 8500, "⚡", List.of("Frontend"), "#ff3e00", null),
            new TemplateDto(null, "Astro", "CodeSandbox", "₱ 8.1k", 8100, "🚀", List.of("Frontend"), "#ff5d01", null),
            new TemplateDto(null, "Nuxt", "CodeSandbox", "₱ 7.0k", 7000, "🟩", List.of("Frontend"), "#00c58e", null),
            new TemplateDto(null, "Solid (Vite)", "CodeSandbox", "₱ 3.5k", 3500, "🔷", List.of("Frontend"), "#2c4f7c", null),
            new TemplateDto(null, "Qwik (Vite)", "CodeSandbox", "₱ 2.4k", 2400, "⚡", List.of("Frontend"), "#18b6f6", null),
            new TemplateDto(null, "React + Chakra", "CodeSandbox", "₱ 1.7k", 1700, "🔵", List.of("Frontend"), "#319795", null),
            new TemplateDto(null, "React Router (Remix)", "CodeSandbox", "₱ 1.6k", 1600, "🧭", List.of("Frontend"), "#121212", null),
            new TemplateDto(null, "React (Rsbuild + TS)", "CodeSandbox", "₱ 1.4k", 1400, "⚛️", List.of("Frontend"), "#61dafb", null),
            new TemplateDto(null, "PHP Starter", "CodeSandbox", "₱ 23.6k", 23600, "🐘", List.of("Backend"), "#777bb4", null),
            new TemplateDto(null, "React Native with Expo", "CodeSandbox", "₱ 15.4k", 15400, "📱", List.of("Frontend"), "#61dafb", null),
            new TemplateDto(null, "Nodebox Starter", "CodeSandbox", "₱ 8.7k", 8700, "📦", List.of("Workspace"), "#6c5ce7", null),
            new TemplateDto(null, "Go", "CodeSandbox", "₱ 8.7k", 8700, "🐹", List.of("Backend"), "#00add8", null),
            new TemplateDto(null, "Bun", "CodeSandbox", "₱ 5.3k", 5300, "🥟", List.of("Server"), "#fbf0df", null),
            new TemplateDto(null, "Jupyter", "CodeSandbox", "₱ 5.2k", 5200, "📓", List.of("Workspace"), "#f37626", null),
            new TemplateDto(null, "Create-T3-app", "CodeSandbox", "₱ 4.4k", 4400, "⚡", List.of("Frontend"), "#000000", null),
            new TemplateDto(null, "Astro Tailwind Starter", "CodeSandbox", "₱ 3.9k", 3900, "🚀", List.of("Frontend"), "#ff5d01", null),
            new TemplateDto(null, "Cloudflare Workers (Simple)", "CodeSandbox", "₱ 3.9k", 3900, "☁️", List.of("Server"), "#f38020", null),
            new TemplateDto(null, "Deno", "CodeSandbox", "₱ 3.4k", 3400, "🦕", List.of("Server"), "#000000", null),
            new TemplateDto(null, "Next.js+Postgres", "CodeSandbox", "₱ 3.1k", 3100, "▲", List.of("Backend", "Frontend"), "#000000", null),
            new TemplateDto(null, "Nest", "CodeSandbox", "₱ 2.9k", 2900, "🦅", List.of("Backend"), "#e0234e", null),
            new TemplateDto(null, "Gatsby", "CodeSandbox", "₱ 2.5k", 2500, "🚀", List.of("Frontend"), "#663399", null),
            new TemplateDto(null, "Python OpenAI", "CodeSandbox", "₱ 2.3k", 2300, "🤖", List.of("Backend"), "#3776ab", null),
            new TemplateDto(null, "Docusaurus", "CodeSandbox", "₱ 2.2k", 2200, "🦖", List.of("Frontend"), "#3e8e7e", null),
            new TemplateDto(null, "Headless Browser (Chromium)", "CodeSandbox", "₱ 2.1k", 2100, "🌐", List.of("Browser"), "#4285f4", null),
            new TemplateDto(null, "Python Selenium", "CodeSandbox", "₱ 1.9k", 1900, "🤖", List.of("Browser"), "#3776ab", null),
            new TemplateDto(null, "Deno Fresh", "CodeSandbox", "₱ 1.9k", 1900, "🦕", List.of("Server"), "#000000", null),
            new TemplateDto(null, "FastHTML Application", "CodeSandbox", "₱ 1.9k", 1900, "🚀", List.of("Server"), "#e34f26", null),
            new TemplateDto(null, "Elixir", "CodeSandbox", "₱ 1.7k", 1700, "💜", List.of("Backend"), "#4e2a8e", null),
            new TemplateDto(null, "Storybook (React)", "CodeSandbox", "₱ 1.6k", 1600, "📖", List.of("Frontend"), "#ff4785", null),
            new TemplateDto(null, "Rust & Serde", "CodeSandbox", "₱ 1.6k", 1600, "🦀", List.of("Server"), "#dea584", null),
            new TemplateDto(null, "Pytorch", "CodeSandbox", "₱ 1.3k", 1300, "🔥", List.of("Workspace", "Backend"), "#ee4c2c", null),
            new TemplateDto(null, "Hono + Next.js", "CodeSandbox", "₱ 1.3k", 1300, "⚡", List.of("Frontend"), "#000000", null),
            new TemplateDto(null, "TanStack Start", "CodeSandbox", "₱ 1.3k", 1300, "📊", List.of("Frontend"), "#ff4154", null),
            new TemplateDto(null, "Solid Start", "CodeSandbox", "₱ 1.3k", 1300, "🔷", List.of("Frontend"), "#2c4f7c", null),
            new TemplateDto(null, "Tensorflow", "CodeSandbox", "₱ 1.3k", 1300, "🧠", List.of("Workspace", "Backend"), "#ff6f00", null),
            new TemplateDto(null, "React (Farm FE + TS)", "CodeSandbox", "₱ 1.2k", 1200, "⚛️", List.of("Frontend"), "#61dafb", null),
            new TemplateDto(null, "Astro Starlight Documentation", "CodeSandbox", "₱ 1.2k", 1200, "📚", List.of("Frontend"), "#ff5d01", null),
            new TemplateDto(null, "Gleam", "CodeSandbox", "₱ 1.2k", 1200, "✨", List.of("Backend"), "#ffaff3", null),
            new TemplateDto(null, "Nuxt Todos on the Edge", "CodeSandbox", "₱ 1.2k", 1200, "🟩", List.of("Frontend"), "#00c58e", null),

            // --- additional templates ---
            new TemplateDto(null, "Django", "CodeSandbox", "₱ 6.8k", 6800, "🐍", List.of("Backend"), "#092e20", null),
            new TemplateDto(null, "Spring Boot", "CodeSandbox", "₱ 5.9k", 5900, "🍃", List.of("Backend", "Server"), "#6db33f", null),
            new TemplateDto(null, "Laravel", "CodeSandbox", "₱ 4.1k", 4100, "🅻", List.of("Backend"), "#ff2d20", null),
            new TemplateDto(null, "Puppeteer", "CodeSandbox", "₱ 2.6k", 2600, "🎭", List.of("Browser"), "#40b5a4", null),
            new TemplateDto(null, "Playwright", "CodeSandbox", "₱ 2.4k", 2400, "🎬", List.of("Browser"), "#2ead33", null),
            new TemplateDto(null, "Redis Playground", "CodeSandbox", "₱ 3.3k", 3300, "🟥", List.of("Server", "Workspace"), "#dc382d", null),
            new TemplateDto(null, "GraphQL Yoga", "CodeSandbox", "₱ 2.0k", 2000, "🌸", List.of("Backend", "Server"), "#e10098", null),
            new TemplateDto(null, "Kotlin", "CodeSandbox", "₱ 1.5k", 1500, "🟪", List.of("Backend"), "#7f52ff", null),
            new TemplateDto(null, "Svelte", "CodeSandbox", "₱ 5.0k", 5000, "🧡", List.of("Popular", "Frontend"), "#ff3e00", null),
            new TemplateDto(null, "Remix (Full Stack)", "CodeSandbox", "₱ 1.8k", 1800, "💿", List.of("Frontend", "Backend"), "#121212", null)
        );
    }
}