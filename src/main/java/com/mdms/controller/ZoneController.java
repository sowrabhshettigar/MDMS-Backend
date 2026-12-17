package com.mdms.controller;

import com.mdms.dto.ZoneRequest;
import com.mdms.dto.ZoneResponse;
import com.mdms.service.ZoneService;

import jakarta.validation.Valid;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/zones")
public class ZoneController {

    private final ZoneService zoneService;

    public ZoneController(ZoneService zoneService) {
        this.zoneService = zoneService;
    }

    @PostMapping
    public ResponseEntity<ZoneResponse> createZone(
            @Valid @RequestBody ZoneRequest request) {

        ZoneResponse response = zoneService.createZone(request);

        return ResponseEntity.status(HttpStatus.CREATED).body(response);
    }

    @GetMapping
    public ResponseEntity<List<ZoneResponse>> getAllZones() {

        return ResponseEntity.ok(zoneService.getAllZones());
    }

    @GetMapping("/{id}")
    public ResponseEntity<ZoneResponse> getZoneById(
            @PathVariable Long id) {

        return ResponseEntity.ok(zoneService.getZoneById(id));
    }

    @PutMapping("/{id}")
    public ResponseEntity<ZoneResponse> updateZone(
            @PathVariable Long id,
            @Valid @RequestBody ZoneRequest request) {

        ZoneResponse response = zoneService.updateZone(id, request);

        return ResponseEntity.ok(response);
    }

    @PatchMapping("/{id}/deactivate")
    public ResponseEntity<ZoneResponse> deactivateZone(
            @PathVariable Long id) {

        ZoneResponse response = zoneService.deactivateZone(id);

        return ResponseEntity.ok(response);
    }

}
