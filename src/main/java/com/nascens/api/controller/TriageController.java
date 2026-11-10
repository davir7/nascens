
package com.nascens.api.controller;

import com.nascens.api.dto.*;
import com.nascens.api.service.TriageService;

import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;

import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/triage")
@RequiredArgsConstructor
public class TriageController {

    private final TriageService triageService;

    @PostMapping
    public TriageResponseDTO analyze(
            @Valid @RequestBody TriageRequestDTO request
    ) {
        return triageService.analyze(request);
    }
}
