package com.nucleus.playgroundservice.dto;

import com.nucleus.playgroundservice.model.*;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class LanguageConfigDto {
    private String id;
    private String name;
    private String version;
    private String monacoLanguage;
    private String defaultFileName;
    private String extension;
    private LanguageCategory category;
    private String templateCode;
    private String pistonLanguage;
    private String pistonVersion;
    private Integer judge0Id;
    private String iconColor;
}