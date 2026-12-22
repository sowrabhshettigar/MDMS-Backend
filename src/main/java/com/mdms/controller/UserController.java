
package com.mdms.controller;

import com.mdms.dto.CreateCustomerRequest;
import com.mdms.dto.CreateZoneAdminRequest;
import com.mdms.dto.UserResponse;
import com.mdms.dto.UserUpdateRequest;
import com.mdms.service.UserService;

import jakarta.validation.Valid;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/users")
public class UserController {

    private final UserService userService;

    public UserController(UserService userService) {
        this.userService = userService;
    }

    // Enterprise creates a Zone Admin
    @PostMapping("/zone-admins")
    public ResponseEntity<UserResponse> createZoneAdmin(
            @Valid @RequestBody CreateZoneAdminRequest request) {

        UserResponse response = userService.createZoneAdmin(request);

        return ResponseEntity.status(HttpStatus.CREATED).body(response);
    }

    // Zone Admin creates a Customer
    @PostMapping("/zones/{zoneId}/customers")
    public ResponseEntity<UserResponse> createCustomer(
            @PathVariable Long zoneId,
            @Valid @RequestBody CreateCustomerRequest request) {

        UserResponse response = userService.createCustomer(request, zoneId);

        return ResponseEntity.status(HttpStatus.CREATED).body(response);
    }

    // Retrieve all users
    @GetMapping
    public ResponseEntity<List<UserResponse>> getAllUsers() {

        return ResponseEntity.ok(userService.getAllUsers());
    }

    // Get User By Id
    @GetMapping("/{id}")
    public ResponseEntity<UserResponse> getUserById(
            @PathVariable Long id) {

        return ResponseEntity.ok(userService.getUserById(id));
    }

    // Update user by Id
    @PutMapping("/{id}")
    public ResponseEntity<UserResponse> updateUser(
            @PathVariable Long id,
            @Valid @RequestBody UserUpdateRequest request) {

        return ResponseEntity.ok(
                userService.updateUser(id, request));
    }

    // Deactivate User
    @PatchMapping("/{id}/deactivate")
    public ResponseEntity<UserResponse> deactivateUser(
            @PathVariable Long id) {

        return ResponseEntity.ok(userService.deactivateUser(id));
    }

    // Activate User
    @PatchMapping("/{id}/activate")
    public ResponseEntity<UserResponse> activateUser(
            @PathVariable Long id) {

        return ResponseEntity.ok(userService.activateUser(id));
    }

}