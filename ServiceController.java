package com.YouTubem1.user.controller;

//import com.YouTubem1.user.repository.ServiceRepository;
// import com.YouTubem1.user.entity.Service;
import com.YouTubem1.user.dto.ServiceRequestDTO;
import com.YouTubem1.user.dto.ServiceResponseDTO;
import com.YouTubem1.user.service.ServiceService;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("/services")
public class ServiceController {

    private final ServiceService serviceService;

    public ServiceController(ServiceService serviceService) {
        this.serviceService = serviceService;
    }

    @PostMapping
    @PreAuthorize("hasRole('ADMIN')")
    public ResponseEntity<ServiceResponseDTO> createService(@RequestBody ServiceRequestDTO dto) {
        ServiceResponseDTO resp = serviceService.createService(dto);
        return ResponseEntity.ok(resp);
    }
    
    @PostMapping("/bulk")
    @PreAuthorize("hasRole('ADMIN')")
    public ResponseEntity<List<ServiceResponseDTO>> createServicesBulk(
            @RequestBody List<ServiceRequestDTO> dtos) {
        List<ServiceResponseDTO> responses = serviceService.createServicesBulk(dtos);
        return ResponseEntity.ok(responses);
    }

    @GetMapping("/{id}")
    @PreAuthorize("hasAnyRole('ADMIN', 'USER')")
    public ResponseEntity<ServiceResponseDTO> getById(@PathVariable Long id) {
        return ResponseEntity.ok(serviceService.getServiceById(id));
    }
    

    @GetMapping
    public ResponseEntity<List<ServiceResponseDTO>> getAll() {
        return ResponseEntity.ok(serviceService.getAllServices());
    }

    @PutMapping("/{id}")
    @PreAuthorize("hasRole('ADMIN')")
    public ResponseEntity<ServiceResponseDTO> update(@PathVariable Long id, @RequestBody ServiceRequestDTO dto) {
        return ResponseEntity.ok(serviceService.updateService(id, dto));
    }

    @PatchMapping("/{id}")
    @PreAuthorize("hasRole('ADMIN')")
    public ResponseEntity<ServiceResponseDTO> patchService(@PathVariable Long id, @RequestBody ServiceRequestDTO dto) {
        ServiceResponseDTO updatedService = serviceService.patchService(id, dto);
        return ResponseEntity.ok(updatedService);
    }


    @DeleteMapping("/{id}")
    @PreAuthorize("hasRole('ADMIN')")
    public ResponseEntity<Void> delete(@PathVariable Long id) {
        serviceService.deleteService(id);
        return ResponseEntity.noContent().build();
    }
    
}
