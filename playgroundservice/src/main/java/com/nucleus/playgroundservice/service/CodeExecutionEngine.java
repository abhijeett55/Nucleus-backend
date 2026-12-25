package com.nucleus.playgroundservice.service;

import com.nucleus.playgroundservice.dto.*;

public interface CodeExecutionEngine {
    ExecuteCodeResponse execute(ExecuteCodeRequest request, LanguageConfigDto languageConfig);
    String getEngineName();
}