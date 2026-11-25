package com.projet.voxcare.controller;

import com.projet.voxcare.dto.AuthResponse;
import com.projet.voxcare.dto.LoginRequest;
import com.projet.voxcare.model.User;
import com.projet.voxcare.repository.UserRepository;
import com.projet.voxcare.security.JwtService;
import com.projet.voxcare.service.AuthService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/auth")
@CrossOrigin(origins = "http://localhost:4200")
@RequiredArgsConstructor
public class AuthController {

    private final AuthenticationManager authenticationManager;
    private final UserRepository userRepository;
    private final JwtService jwtService;
    private final AuthService authService; // ✅ On réinjecte le service pour le register

    // ==========================================
    // 1. LOGIN (Génération du Token JWT)
    // ==========================================
    @PostMapping("/login")
    public ResponseEntity<AuthResponse> login(@RequestBody LoginRequest request) {
        // Authentification (Vérifie email et mot de passe)
        authenticationManager.authenticate(
                new UsernamePasswordAuthenticationToken(request.getEmail(), request.getPassword())
        );

        // Récupération de l'utilisateur
        User user = userRepository.findByEmail(request.getEmail()).orElseThrow();

        // Génération du Token JWT
        String jwtToken = jwtService.generateToken(user);

        // Renvoi de la réponse au Frontend
        return ResponseEntity.ok(new AuthResponse(
                jwtToken, 
                user.getRole().name(), 
                user.getNom(), 
                user.getId()
        ));
    }

    // ==========================================
    // 2. REGISTER (Inscription)
    // ==========================================
    @PostMapping("/register")
    public ResponseEntity<User> register(
            @RequestBody User user, 
            @RequestParam(required = false) Long structureId) {
        
        // On appelle la méthode register du service (qui gère le hachage du mot de passe)
        User nouvelUtilisateur = authService.register(user, structureId);
        
        return ResponseEntity.ok(nouvelUtilisateur);
    }
}