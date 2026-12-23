package com.mdms.service;

import com.mdms.dto.CreateMeterRequest;
import com.mdms.dto.MeterResponse;
import com.mdms.dto.UpdateMeterRequest;
import com.mdms.entity.*;
import com.mdms.exception.ResourceNotFoundException;
import com.mdms.repository.MeterRepository;
import com.mdms.repository.UserRepository;
import com.mdms.repository.ZoneRepository;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
public class MeterService {

    private final MeterRepository meterRepository;
    private final UserRepository userRepository;
    private final ZoneRepository zoneRepository;

    public MeterService(
            MeterRepository meterRepository,
            UserRepository userRepository,
            ZoneRepository zoneRepository) {

        this.meterRepository = meterRepository;
        this.userRepository = userRepository;
        this.zoneRepository = zoneRepository;
    }

    // Create meter
    @Transactional
    public MeterResponse createMeter(CreateMeterRequest request) {

        // Check duplicate meter number
        if (meterRepository.existsByMeterNumber(request.meterNumber())) {
            throw new IllegalArgumentException(
                    "Meter number is already registered");
        }

        // Find owner
        User owner = userRepository.findById(request.ownerId())
                .orElseThrow(() -> new ResourceNotFoundException(
                        "Customer not found with ID: " + request.ownerId()));

        // Verify owner is a customer
        if (owner.getRole() != UserRole.CUSTOMER) {
            throw new IllegalArgumentException(
                    "Meter owner must be a customer");
        }

        // Find zone
        Zone zone = zoneRepository.findById(request.zoneId())
                .orElseThrow(() -> new ResourceNotFoundException(
                        "Zone not found with ID: " + request.zoneId()));

        // Verify customer belongs to selected zone
        if (owner.getZone() == null ||
                !owner.getZone().getId().equals(zone.getId())) {

            throw new IllegalArgumentException(
                    "Customer does not belong to the selected zone");
        }

        Meter meter = new Meter();

        meter.setMeterNumber(request.meterNumber());
        meter.setOwner(owner);
        meter.setZone(zone);
        meter.setInstalledDate(request.installedDate());
        meter.setTariffCategory(request.tariffCategory());
        meter.setStatus(MeterStatus.ACTIVE);

        Meter savedMeter = meterRepository.save(meter);

        return mapToResponse(savedMeter);
    }

    // Get all meters
    @Transactional(readOnly = true)
    public List<MeterResponse> getAllMeters() {

        return meterRepository.findAll()
                .stream()
                .map(this::mapToResponse)
                .toList();
    }

    // Get meter by ID
    @Transactional(readOnly = true)
    public MeterResponse getMeterById(Long id) {

        Meter meter = meterRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException(
                        "Meter not found with ID: " + id));

        return mapToResponse(meter);
    }

    @Transactional
    public MeterResponse updateMeter(Long id, UpdateMeterRequest request) {

        Meter meter = meterRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException(
                        "Meter not found with ID: " + id));

        // Check duplicate meter number, excluding current meter
        if (!meter.getMeterNumber().equals(request.meterNumber())
                && meterRepository.existsByMeterNumber(request.meterNumber())) {
            throw new IllegalArgumentException(
                    "Meter number is already registered");
        }

        User owner = userRepository.findById(request.ownerId())
                .orElseThrow(() -> new ResourceNotFoundException(
                        "Customer not found with ID: " + request.ownerId()));

        if (owner.getRole() != UserRole.CUSTOMER) {
            throw new IllegalArgumentException(
                    "Meter owner must be a customer");
        }

        Zone zone = zoneRepository.findById(request.zoneId())
                .orElseThrow(() -> new ResourceNotFoundException(
                        "Zone not found with ID: " + request.zoneId()));

        if (owner.getZone() == null ||
                !owner.getZone().getId().equals(zone.getId())) {
            throw new IllegalArgumentException(
                    "Customer does not belong to the selected zone");
        }

        meter.setMeterNumber(request.meterNumber());
        meter.setOwner(owner);
        meter.setZone(zone);
        meter.setInstalledDate(request.installedDate());
        meter.setTariffCategory(request.tariffCategory());

        return mapToResponse(meterRepository.save(meter));
    }

    @Transactional
    public MeterResponse deactivateMeter(Long id) {

        Meter meter = meterRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException(
                        "Meter not found with ID: " + id));

        meter.setStatus(MeterStatus.DEACTIVATED);

        return mapToResponse(meterRepository.save(meter));
    }

    @Transactional
    public MeterResponse activateMeter(Long id) {

        Meter meter = meterRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException(
                        "Meter not found with ID: " + id));

        meter.setStatus(MeterStatus.ACTIVE);

        return mapToResponse(meterRepository.save(meter));
    }

    // Convert Entity to Response DTO
    private MeterResponse mapToResponse(Meter meter) {

        return new MeterResponse(
                meter.getId(),
                meter.getMeterNumber(),
                meter.getOwner().getId(),
                meter.getOwner().getName(),
                meter.getZone().getId(),
                meter.getZone().getName(),
                meter.getStatus(),
                meter.getLastReading(),
                meter.getInstalledDate(),
                meter.getTariffCategory());
    }
}