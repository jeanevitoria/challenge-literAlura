package com.alura.challenge.api.dto;

import java.util.List;

public record APIResponse<T>(
        int count,
        String next,
        String previous,
        List<T> results
) {}
