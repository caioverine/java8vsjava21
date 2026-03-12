package com.caiovincius.dto;

import java.time.LocalDateTime;

public record ApiResponse<T>(
    String status,
    T dados,
    LocalDateTime timestamp
) {}