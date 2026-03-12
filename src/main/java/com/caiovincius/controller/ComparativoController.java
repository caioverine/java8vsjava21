package com.caiovincius.controller;

import com.caiovincius.dto.ApiResponse;
import com.caiovincius.service.PatternMatchingService;
import com.caiovincius.service.VirtualThreadService;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import java.time.LocalDateTime;

@RestController
@RequestMapping("/api/v1")
@RequiredArgsConstructor
public class ComparativoController {

    private final PatternMatchingService patternService;
    private final VirtualThreadService virtualThreadService;

    @GetMapping("/health")
    public ApiResponse<String> health() {
        return new ApiResponse<>("sucesso", "API rodando com Java 21!", LocalDateTime.now());
    }

    @GetMapping("/pattern-matching")
    public ApiResponse<String> testarPatternMatching() {
        String resultado = patternService.demonstrarPatternMatching();
        return new ApiResponse<>("sucesso", resultado, LocalDateTime.now());
    }

    @GetMapping("/virtual-threads")
    public ApiResponse<String> testarVirtualThreads() throws InterruptedException {
        String resultado = virtualThreadService.demonstrarVirtualThreads();
        return new ApiResponse<>("sucesso", resultado, LocalDateTime.now());
    }
}