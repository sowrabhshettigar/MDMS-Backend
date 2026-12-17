package com.mdms.service;

import com.mdms.entity.Zone;
import com.mdms.entity.ZoneStatus;
import com.mdms.exception.ResourceNotFoundException;
import com.mdms.repository.ZoneRepository;
import org.springframework.stereotype.Service;
import java.util.List;

import com.mdms.dto.ZoneRequest;
import com.mdms.dto.ZoneResponse;

@Service
public class ZoneService {

    private final ZoneRepository zoneRepository;

    public ZoneService(ZoneRepository zoneRepository) {
        this.zoneRepository = zoneRepository;
    }

    public ZoneResponse createZone(ZoneRequest request) {
        Zone zone = new Zone();

        zone.setName(request.getName());
        zone.setLocation(request.getLocation());
        zone.setPincode(request.getPincode());
        zone.setDescription(request.getDescription());
        zone.setLatitude(request.getLatitude());
        zone.setLongitude(request.getLongitude());

        Zone savedZone = zoneRepository.save(zone);

        return new ZoneResponse(
                savedZone.getId(),
                savedZone.getName(),
                savedZone.getLocation(),
                savedZone.getPincode(),
                savedZone.getDescription(),
                savedZone.getLatitude(),
                savedZone.getLongitude(),
                savedZone.getStatus());
    }

    public List<ZoneResponse> getAllZones() {

        return zoneRepository.findAll()
                .stream()
                .map(zone -> new ZoneResponse(
                        zone.getId(),
                        zone.getName(),
                        zone.getLocation(),
                        zone.getPincode(),
                        zone.getDescription(),
                        zone.getLatitude(),
                        zone.getLongitude(),
                        zone.getStatus()))
                .toList();
    }

    public ZoneResponse getZoneById(Long id) {

        Zone zone = zoneRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Zone not found with ID: " + id));

        return new ZoneResponse(
                zone.getId(),
                zone.getName(),
                zone.getLocation(),
                zone.getPincode(),
                zone.getDescription(),
                zone.getLatitude(),
                zone.getLongitude(),
                zone.getStatus());
    }

    public ZoneResponse updateZone(Long id, ZoneRequest request) {

        Zone zone = zoneRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Zone not found with ID: " + id));

        zone.setName(request.getName());
        zone.setLocation(request.getLocation());
        zone.setPincode(request.getPincode());
        zone.setDescription(request.getDescription());
        zone.setLatitude(request.getLatitude());
        zone.setLongitude(request.getLongitude());

        Zone updatedZone = zoneRepository.save(zone);

        return new ZoneResponse(
                updatedZone.getId(),
                updatedZone.getName(),
                updatedZone.getLocation(),
                updatedZone.getPincode(),
                updatedZone.getDescription(),
                updatedZone.getLatitude(),
                updatedZone.getLongitude(),
                updatedZone.getStatus());
    }

    public ZoneResponse deactivateZone(Long id) {

        Zone zone = zoneRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Zone not found with ID: " + id));

        zone.setStatus(ZoneStatus.DEACTIVATED);

        Zone updatedZone = zoneRepository.save(zone);

        return new ZoneResponse(
                updatedZone.getId(),
                updatedZone.getName(),
                updatedZone.getLocation(),
                updatedZone.getPincode(),
                updatedZone.getDescription(),
                updatedZone.getLatitude(),
                updatedZone.getLongitude(),
                updatedZone.getStatus());
    }

}
