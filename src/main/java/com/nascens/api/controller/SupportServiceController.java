
package com.nascens.api.controller;

import com.nascens.api.dto.SupportServiceDTO;
import com.nascens.api.service.SupportServiceService;

import lombok.RequiredArgsConstructor;

import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/services")
@RequiredArgsConstructor
public class SupportServiceController {

    private final SupportServiceService service;

    @GetMapping
    public List<SupportServiceDTO> findByNeedAndLocation(
            @RequestParam String need,
            @RequestParam String city,
            @RequestParam String state
    ) {

        return service.findByNeedAndLocation(
                need,
                city,
                state
        );
    }
}
