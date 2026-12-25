package com.nucleus.playgroundservice.controller;

import com.nucleus.playgroundservice.dto.*;
import com.nucleus.playgroundservice.service.*;
import jakarta.validation.Valid;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/v1/execute")
public class CodeExecutionController {

    private final CodeExecutionService codeExecutionService;

    public CodeExecutionController(CodeExecutionService codeExecutionService) {
        this.codeExecutionService = codeExecutionService;
    }


    @PostMapping
    public ResponseEntity<ExecuteCodeResponse> executeCode(@RequestBody @Valid ExecuteCodeRequest request) {
        ExecuteCodeResponse response = codeExecutionService.executeCode(request);
        return ResponseEntity.ok(response);
    }

    /**
     * POST /api/v1/execute/testcases
     * Execute source code against a batch of competitive programming test cases
     */
    @PostMapping("/testcases")
    public ResponseEntity<BatchTestCaseResponse> executeBatchTestCases(@RequestBody @Valid BatchTestCaseRequest request) {
        BatchTestCaseResponse response = codeExecutionService.executeBatchTestCases(request);
        return ResponseEntity.ok(response);
    }
}