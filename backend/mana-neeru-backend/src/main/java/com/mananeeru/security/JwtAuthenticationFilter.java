
package com.mananeeru.security;

import jakarta.servlet.FilterChain;
import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.security.core.userdetails.User;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.web.authentication.WebAuthenticationDetailsSource;
import org.springframework.stereotype.Component;
import org.springframework.web.filter.OncePerRequestFilter;

import com.mananeeru.repository.ResidentRepository;

import java.io.IOException;
import java.util.Collections;

@Component
public class JwtAuthenticationFilter extends OncePerRequestFilter {

    private final JwtService jwtService;
    private final ResidentRepository residentRepository;

    public JwtAuthenticationFilter(
        JwtService jwtService,
        ResidentRepository residentRepository) {

    this.jwtService = jwtService;
    this.residentRepository = residentRepository;
}

    @Override
    protected void doFilterInternal(
            HttpServletRequest request,
            HttpServletResponse response,
            FilterChain filterChain)
            throws ServletException, IOException {

        // Read Authorization header
        String authHeader = request.getHeader("Authorization");

        // No token: let Spring Security handle authentication
        if (authHeader == null || !authHeader.startsWith("Bearer ")) {
            filterChain.doFilter(request, response);
            return;
        }

        // Extract JWT
        String token = authHeader.substring(7);

        try {
            // Extract resident mobile number from JWT
            String mobileNumber = jwtService.extractUsername(token);
            // Check whether resident exists in PostgreSQL
            var resident = residentRepository.findByMobileNumber(mobileNumber);

            if (resident.isEmpty()) {
             throw new IllegalArgumentException("Resident account not found");
            }

            if (mobileNumber == null || mobileNumber.isBlank()) {
                throw new IllegalArgumentException("Invalid JWT subject");
            }

            // Authenticate only if not already authenticated
            if (SecurityContextHolder.getContext().getAuthentication() == null) {

                // Validate token signature and expiration
                if (!jwtService.isTokenValid(token, mobileNumber)) {
                    throw new IllegalArgumentException("Invalid or expired JWT");
                }

                UserDetails userDetails = User.withUsername(mobileNumber)
                        .password("")
                        .authorities(Collections.emptyList())
                        .build();

                UsernamePasswordAuthenticationToken authentication =
                        new UsernamePasswordAuthenticationToken(
                                userDetails,
                                null,
                                userDetails.getAuthorities()
                        );

                authentication.setDetails(
                        new WebAuthenticationDetailsSource()
                                .buildDetails(request)
                );

                SecurityContextHolder.getContext()
                        .setAuthentication(authentication);
            }

        } catch (Exception exception) {

            // Reject invalid or expired token immediately
            SecurityContextHolder.clearContext();

            response.sendError(
                    HttpServletResponse.SC_UNAUTHORIZED,
                    "Invalid or expired authentication token"
            );

            return;
        }

        filterChain.doFilter(request, response);
    }
}
