package com.projet.voxcare.dto;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor // ✅ Génère le constructeur avec tous les arguments
@NoArgsConstructor
public class AuthResponse {
    private String token;
    private String role;
    private String nom;
    private Long id;
}