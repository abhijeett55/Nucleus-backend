package com.nucleus.playgroundservice.controller;

import com.nucleus.playgroundservice.dto.*;
import com.nucleus.playgroundservice.service.*;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/v1/languages")
public class LanguageController {

    private final LanguageCatalogService languageCatalogService;

    public LanguageController(LanguageCatalogService languageCatalogService) {
        this.languageCatalogService = languageCatalogService;
    }

    @GetMapping
    public ResponseEntity<List<LanguageConfigDto>> getAllLanguages() {
        return ResponseEntity.ok(languageCatalogService.getAllLanguages());
    }

    @GetMapping("/{languageId}")
    public ResponseEntity<LanguageConfigDto> getLanguageById(@PathVariable String languageId) {
        return languageCatalogService.getLanguageById(languageId)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }
}