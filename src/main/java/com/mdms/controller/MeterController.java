package com.mdms.controller;

import com.mdms.dto.CreateMeterRequest;
import com.mdms.dto.MeterResponse;
import com.mdms.dto.UpdateMeterRequest;
import com.mdms.service.MeterService;

import jakarta.validation.Valid;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/meters")
public class MeterController {

    private final MeterService meterService;

    public MeterController(MeterService meterService) {
        this.meterService = meterService;
    }

    // Create meter
    @PostMapping
    public ResponseEntity<MeterResponse> createMeter(
            @Valid @RequestBody CreateMeterRequest request) {

        MeterResponse response = meterService.createMeter(request);

        return ResponseEntity.status(HttpStatus.CREATED).body(response);
    }

    // Get all meters
    @GetMapping
    public ResponseEntity<List<MeterResponse>> getAllMeters() {

        return ResponseEntity.ok(meterService.getAllMeters());
    }

    // Get meter by ID
    @GetMapping("/{id}")
    public ResponseEntity<MeterResponse> getMeterById(
            @PathVariable Long id) {

        return ResponseEntity.ok(meterService.getMeterById(id));
    }

    // Update meter
    @PutMapping("/{id}")
    public ResponseEntity<MeterResponse> updateMeter(
            @PathVariable Long id,
            @Valid @RequestBody UpdateMeterRequest request) {

        return ResponseEntity.ok(
                meterService.updateMeter(id, request));
    }

    // Deactivate meter
    @PatchMapping("/{id}/deactivate")
    public ResponseEntity<MeterResponse> deactivateMeter(
            @PathVariable Long id) {

        return ResponseEntity.ok(
                meterService.deactivateMeter(id));
    }

    // Activate meter
    @PatchMapping("/{id}/activate")
    public ResponseEntity<MeterResponse> activateMeter(
            @PathVariable Long id) {

        return ResponseEntity.ok(
                meterService.activateMeter(id));
    }

}