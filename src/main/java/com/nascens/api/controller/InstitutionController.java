
package com.nascens.api.controller;

import com.nascens.api.dto.InstitutionDTO;
import com.nascens.api.service.InstitutionService;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/institutions")
@RequiredArgsConstructor
public class InstitutionController {

    private final InstitutionService institutionService;

    @GetMapping
    public List<InstitutionDTO> findAll() {
        return institutionService.findAll();
    }
}
