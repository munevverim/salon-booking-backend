package com.munevver.salon_booking.controller;

import com.munevver.salon_booking.model.ServiceEntity;
import com.munevver.salon_booking.repository.ServiceRepository;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/services")
@CrossOrigin(origins = "*")
public class ServiceController {

    private final ServiceRepository serviceRepository;

    public ServiceController(ServiceRepository serviceRepository) {
        this.serviceRepository = serviceRepository;
    }


    @GetMapping
    public List<ServiceEntity> getActiveServices() {
        return serviceRepository.findByActiveTrue();
    }


    @GetMapping("/{id}")
    public ResponseEntity<ServiceEntity> getById(@PathVariable Long id) {
        return serviceRepository.findById(id)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }


    @PostMapping
    public ServiceEntity create(@RequestBody ServiceEntity service) {
        service.setId(null); // güvenli olsun
        return serviceRepository.save(service);
    }


    @PutMapping("/{id}")
    public ResponseEntity<ServiceEntity> update(@PathVariable Long id,
                                                @RequestBody ServiceEntity updated) {
        return serviceRepository.findById(id)
                .map(existing -> {
                    existing.setName(updated.getName());
                    existing.setDescription(updated.getDescription());
                    existing.setDurationMinutes(updated.getDurationMinutes());
                    existing.setPrice(updated.getPrice());
                    existing.setActive(updated.isActive());
                    return ResponseEntity.ok(serviceRepository.save(existing));
                })
                .orElse(ResponseEntity.notFound().build());
    }


    @DeleteMapping("/{id}")
    public ResponseEntity<Void> delete(@PathVariable Long id) {
        if (!serviceRepository.existsById(id)) {
            return ResponseEntity.notFound().build();
        }
        serviceRepository.deleteById(id);
        return ResponseEntity.noContent().build();
    }
}
