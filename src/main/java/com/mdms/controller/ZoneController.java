package com.mdms.controller;

import com.mdms.entity.Zone;
import com.mdms.service.ZoneService;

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
    public ResponseEntity<Zone> createZone(@RequestBody Zone zone) {

        Zone savedZone = zoneService.createZone(zone);

        return ResponseEntity
                .status(HttpStatus.CREATED)
                .body(savedZone);
    }

    @GetMapping
    public ResponseEntity<List<Zone>> getAllZones() {

        List<Zone> zones = zoneService.getAllZones();

        return ResponseEntity.ok(zones);
    }
}