package com.klu.newsportal.controller;

import com.klu.newsportal.entity.PortalUser;
import com.klu.newsportal.repository.PortalUserRepository;
import org.springframework.data.domain.Sort;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/api/users")
@CrossOrigin(origins = "http://localhost:5173")
public class PortalUserController {

    private final PortalUserRepository portalUserRepository;

    public PortalUserController(PortalUserRepository portalUserRepository) {
        this.portalUserRepository = portalUserRepository;
    }

    @GetMapping
    public List<PortalUser> getUsers() {
        return portalUserRepository.findAll(Sort.by("id"));
    }

    @PostMapping
    public ResponseEntity<?> addUser(@RequestBody PortalUser user) {
        if (user.getId() == null || user.getName() == null || user.getName().isBlank()) {
            return ResponseEntity.badRequest().body(Map.of("message", "id and name are required"));
        }
        if (portalUserRepository.existsById(user.getId())) {
            return ResponseEntity.status(HttpStatus.CONFLICT).body(Map.of("message", "User id exists"));
        }
        return ResponseEntity.status(HttpStatus.CREATED).body(portalUserRepository.save(user));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<?> deleteUser(@PathVariable Long id) {
        if (!portalUserRepository.existsById(id)) {
            return ResponseEntity.status(HttpStatus.NOT_FOUND).body(Map.of("message", "User not found"));
        }
        portalUserRepository.deleteById(id);
        return ResponseEntity.ok(Map.of("message", "User deleted"));
    }
}
