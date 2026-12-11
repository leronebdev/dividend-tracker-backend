package com.serverside.dt.controllers;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import com.serverside.dt.dtos.ApplicationSettingsDTO;
import com.serverside.dt.services.ApplicationSettingsService;
import lombok.RequiredArgsConstructor;

@RestController
@RequestMapping("/api/application-settings")
@RequiredArgsConstructor
public class ApplicationSettingsController {

    private final ApplicationSettingsService service;

    @GetMapping("/")
    public ResponseEntity<ApplicationSettingsDTO>
            getPortfolioActivityViewedDate() {

        return ResponseEntity.ok(
                service.getLastPortfolioActivityViewedDate());
    }

    @PutMapping("/viewed")
    public ResponseEntity<ApplicationSettingsDTO>
            updatePortfolioActivityViewedDate() {

        return ResponseEntity.ok(
                service.updateLastPortfolioActivityViewedDate());
    }
}
