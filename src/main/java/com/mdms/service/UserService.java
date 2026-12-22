
package com.mdms.service;

import com.mdms.dto.CreateCustomerRequest;
import com.mdms.dto.CreateZoneAdminRequest;
import com.mdms.dto.UserResponse;
import com.mdms.dto.UserUpdateRequest;
import com.mdms.entity.User;
import com.mdms.entity.UserRole;
import com.mdms.entity.UserStatus;
import com.mdms.entity.Zone;
import com.mdms.exception.EmailAlreadyExistsException;
import com.mdms.exception.ResourceNotFoundException;
import com.mdms.repository.UserRepository;
import com.mdms.repository.ZoneRepository;

import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.UUID;

@Service
public class UserService {

    private final UserRepository userRepository;
    private final ZoneRepository zoneRepository;
    private final PasswordEncoder passwordEncoder;

    public UserService(
            UserRepository userRepository,
            ZoneRepository zoneRepository,
            PasswordEncoder passwordEncoder) {

        this.userRepository = userRepository;
        this.zoneRepository = zoneRepository;
        this.passwordEncoder = passwordEncoder;
    }

    // Create Zone Admin
    @Transactional
    public UserResponse createZoneAdmin(CreateZoneAdminRequest request) {

        checkEmail(request.email());

        Zone zone = zoneRepository.findById(request.zoneId())
                .orElseThrow(() -> new ResourceNotFoundException(
                        "Zone not found with ID: " + request.zoneId()));

        User user = new User();

        user.setName(request.name());
        user.setEmail(request.email());
        user.setPhone(request.phone());
        user.setRole(UserRole.ZONE_ADMIN);
        user.setStatus(UserStatus.ACTIVE);
        user.setZone(zone);

        // Temporary generated credential.
        // It will be delivered through our email service later.
        user.setPasswordHash(
                passwordEncoder.encode(UUID.randomUUID().toString()));

        User savedUser = userRepository.save(user);

        return mapToResponse(savedUser);
    }

    // Create Customer
    @Transactional
    public UserResponse createCustomer(
            CreateCustomerRequest request, Long zoneId) {

        checkEmail(request.email());

        Zone zone = zoneRepository.findById(zoneId)
                .orElseThrow(() -> new ResourceNotFoundException(
                        "Zone not found with ID: " + zoneId));

        User user = new User();

        user.setName(request.name());
        user.setEmail(request.email());
        user.setPhone(request.phone());
        user.setRole(UserRole.CUSTOMER);
        user.setStatus(UserStatus.ACTIVE);
        user.setZone(zone);

        user.setPasswordHash(
                passwordEncoder.encode(UUID.randomUUID().toString()));

        User savedUser = userRepository.save(user);

        return mapToResponse(savedUser);
    }

    // Get All the USers
    @Transactional(readOnly = true)
    public List<UserResponse> getAllUsers() {

        return userRepository.findAll()
                .stream()
                .map(this::mapToResponse)
                .toList();
    }

    // Get Users By Id
    @Transactional(readOnly = true)
    public UserResponse getUserById(Long id) {

        User user = userRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException(
                        "User not found with ID: " + id));

        return mapToResponse(user);
    }

    // Update the User
    @Transactional
    public UserResponse updateUser(
            Long id, UserUpdateRequest request) {

        User user = userRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException(
                        "User not found with ID: " + id));

        // Allow the existing user's email, but reject another user's email.
        userRepository.findByEmail(request.email())
                .filter(existingUser -> !existingUser.getId().equals(id))
                .ifPresent(existingUser -> {
                    throw new EmailAlreadyExistsException(
                            "Email is already registered: " + request.email());
                });

        user.setName(request.name());
        user.setEmail(request.email());
        user.setPhone(request.phone());

        User updatedUser = userRepository.save(user);

        return mapToResponse(updatedUser);
    }

    // Deactivate the User
    @Transactional
    public UserResponse deactivateUser(Long id) {

        User user = userRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException(
                        "User not found with ID: " + id));

        user.setStatus(UserStatus.DEACTIVATED);

        User updatedUser = userRepository.save(user);

        return mapToResponse(updatedUser);

    }

    // Activate the User
    @Transactional
    public UserResponse activateUser(Long id) {

        User user = userRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException(
                        "User not found with ID: " + id));

        user.setStatus(UserStatus.ACTIVE);

        User updatedUser = userRepository.save(user);

        return mapToResponse(updatedUser);
    }

    private void checkEmail(String email) {

        if (userRepository.existsByEmail(email)) {
            throw new EmailAlreadyExistsException(
                    "Email is already registered: " + email);
        }
    }

    private UserResponse mapToResponse(User user) {

        return new UserResponse(
                user.getId(),
                user.getName(),
                user.getEmail(),
                user.getPhone(),
                user.getRole(),
                user.getStatus(),
                user.getZone() != null ? user.getZone().getId() : null,
                user.getZone() != null ? user.getZone().getName() : null);
    }

}