package com.mananeeru.controller;

import com.mananeeru.dto.AuthResponseDTO;
import com.mananeeru.dto.LoginRequestDTO;
import com.mananeeru.dto.ResidentRequestDTO;
import com.mananeeru.dto.ResidentResponseDTO;
import com.mananeeru.service.ResidentService;

import jakarta.validation.Valid;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import com.mananeeru.dto.LoginRequestDTO;
import com.mananeeru.dto.AuthResponseDTO;

@RestController
@RequestMapping("/api/residents")
public class ResidentController {

    private final ResidentService residentService;

    public ResidentController(ResidentService residentService) {
        this.residentService = residentService;
    }

    @PostMapping("/register")
    public ResponseEntity<ResidentResponseDTO> registerResident(
            @Valid @RequestBody ResidentRequestDTO request) {

        ResidentResponseDTO response =
                residentService.registerResident(request);

        return ResponseEntity
                .status(HttpStatus.CREATED)
                .body(response);
    }

    @PostMapping("/login")
public ResponseEntity<AuthResponseDTO> loginResident(
        @Valid @RequestBody LoginRequestDTO request) {

    AuthResponseDTO response =
            residentService.loginResident(request);

    return ResponseEntity.ok(response);
}

@GetMapping("/test/protected")
public ResponseEntity<String> testProtected() {
    return ResponseEntity.ok("Authentication successful!");
}
}