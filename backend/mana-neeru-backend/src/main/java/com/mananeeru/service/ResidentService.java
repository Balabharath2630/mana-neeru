package com.mananeeru.service;

import org.springframework.stereotype.Service;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.crypto.password.PasswordEncoder;

import com.mananeeru.repository.ResidentRepository;
import com.mananeeru.entity.Resident;
import com.mananeeru.dto.ResidentRequestDTO;
import com.mananeeru.dto.ResidentResponseDTO;
import com.mananeeru.dto.LoginRequestDTO;
import com.mananeeru.security.JwtService;
import com.mananeeru.dto.AuthResponseDTO;
import java.util.Optional;

@Service
public class ResidentService {

    private final ResidentRepository residentRepository;
    private final JwtService jwtService;
    private final PasswordEncoder passwordEncoder =
            new BCryptPasswordEncoder();

    public ResidentService(
        ResidentRepository residentRepository,
        JwtService jwtService) {

    this.residentRepository = residentRepository;
    this.jwtService = jwtService;
    // this.passwordEncoder = new BCryptPasswordEncoder();
}

    public ResidentResponseDTO registerResident(ResidentRequestDTO request) {

        if (residentRepository.existsByMobileNumber(
                request.getMobileNumber())) {
            throw new IllegalArgumentException(
                    "Mobile number already registered!");
        }

        Resident resident = new Resident();

        resident.setFullName(request.getFullName());
        resident.setMobileNumber(request.getMobileNumber());
        resident.setVillage(request.getVillage());

        String hashedPassword =
                passwordEncoder.encode(request.getPassword());

        resident.setPasswordHash(hashedPassword);

        Resident savedResident = residentRepository.save(resident);

        return new ResidentResponseDTO(
                savedResident.getId(),
                savedResident.getFullName(),
                savedResident.getMobileNumber(),
                savedResident.getVillage(),
                savedResident.getCreatedAt()
        );
    }
    public AuthResponseDTO loginResident(LoginRequestDTO request) {

    Resident resident = residentRepository
            .findByMobileNumber(request.getMobileNumber())
            .orElseThrow(() ->
                    new IllegalArgumentException(
                            "Invalid mobile number or password!"
                    )
            );

    boolean passwordMatches = passwordEncoder.matches(
            request.getPassword(),
            resident.getPasswordHash()
    );

    if (!passwordMatches) {
        throw new IllegalArgumentException(
                "Invalid mobile number or password!"
        );
    }

    String token = jwtService.generateToken(
            resident.getMobileNumber()
    );

    return new AuthResponseDTO(
            resident.getId(),
            resident.getFullName(),
            resident.getMobileNumber(),
            resident.getVillage(),
            resident.getCreatedAt(),
            token,
            "Bearer"
    );
}
}
