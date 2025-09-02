package com.YouTubem1.user.controller;
import com.YouTubem1.user.dto.UserServiceLinkRequestDTO;
import com.YouTubem1.user.service.UserServiceLinkService;
import com.YouTubem1.user.dto.UserServiceLinkResponseDTO;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("/user_service_links")
public class UserServiceLinkController {

    private final UserServiceLinkService userServiceLinkService;

    @Autowired
    public UserServiceLinkController(UserServiceLinkService userServiceLinkService) {
        this.userServiceLinkService = userServiceLinkService;
    }

    @PostMapping
@PreAuthorize("hasAnyRole('ADMIN', 'USER')")
public ResponseEntity<UserServiceLinkResponseDTO> createUserServiceLink(
        @RequestBody UserServiceLinkRequestDTO requestDTO) {
    UserServiceLinkResponseDTO responseDTO = userServiceLinkService.createUserServiceLink(requestDTO);
    return new ResponseEntity<>(responseDTO, HttpStatus.CREATED);
}


    @GetMapping("/{id}")
    @PreAuthorize("hasAnyRole('ADMIN', 'USER')")
    public ResponseEntity<UserServiceLinkResponseDTO> getUserServiceLinkById(@PathVariable Long id) {
        UserServiceLinkResponseDTO responseDTO = userServiceLinkService.getUserServiceLinkById(id);
        return ResponseEntity.ok(responseDTO);
    }

    @GetMapping
    @PreAuthorize("hasRole('ADMIN')")
    public ResponseEntity<List<UserServiceLinkResponseDTO>> getAllUserServiceLinks() {
        List<UserServiceLinkResponseDTO> responseDTOs = userServiceLinkService.getAllUserServiceLinks();
        return ResponseEntity.ok(responseDTOs);
    }

    @PutMapping("/{id}")
    @PreAuthorize("hasAnyRole('ADMIN', 'USER')")
    public ResponseEntity<UserServiceLinkResponseDTO> updateUserServiceLink(
            @PathVariable Long id, 
            @RequestBody UserServiceLinkRequestDTO requestDTO) {
        UserServiceLinkResponseDTO responseDTO = userServiceLinkService.updateUserServiceLink(id, requestDTO);
        return ResponseEntity.ok(responseDTO);
    }

    @DeleteMapping("/{id}")
    @PreAuthorize("hasAnyRole('ADMIN', 'USER')")
    public ResponseEntity<Void> deleteUserServiceLink(@PathVariable Long id) {
        userServiceLinkService.deleteUserServiceLink(id);
        return ResponseEntity.noContent().build();
    }

    @GetMapping("/user/{userId}")
    @PreAuthorize("hasRole('ADMIN')")
    public ResponseEntity<List<UserServiceLinkResponseDTO>> getUserServiceLinksByUserId(@PathVariable Long userId) {
        List<UserServiceLinkResponseDTO> responseDTOs = userServiceLinkService.getUserServiceLinksByUserId(userId);
        return ResponseEntity.ok(responseDTOs);
    }

    @GetMapping("/service/{serviceId}")
    @PreAuthorize("hasRole('ADMIN')")
    public ResponseEntity<List<UserServiceLinkResponseDTO>> getUserServiceLinksByServiceId(@PathVariable Long serviceId) {
        List<UserServiceLinkResponseDTO> responseDTOs = userServiceLinkService.getUserServiceLinksByServiceId(serviceId);
        return ResponseEntity.ok(responseDTOs);
    }
    // Add other methods like GET if needed
}

