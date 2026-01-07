package com.example.demo.controller;

import com.example.demo.model.CodeRequest;
import com.example.demo.model.CodeResponse;
import com.example.demo.service.CodeExecutionService;
import org.springframework.web.bind.annotation.*;

@RestController
@CrossOrigin
public class CodeExecutionController {

    private final CodeExecutionService codeExecutionService;

    public CodeExecutionController(CodeExecutionService codeExecutionService) {
        this.codeExecutionService = codeExecutionService;
    }

    @PostMapping("/execute")
    public CodeResponse executeCode(@RequestBody CodeRequest request) {
        return codeExecutionService.executeCode(request.getCode());
    }
}
