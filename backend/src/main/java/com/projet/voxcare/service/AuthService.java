package com.projet.voxcare.service;

import com.projet.voxcare.exception.BadRequestException;
import com.projet.voxcare.model.Role;
import com.projet.voxcare.model.Structure;
import com.projet.voxcare.model.User;
import com.projet.voxcare.repository.StructureRepository;
import com.projet.voxcare.repository.UserRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class AuthService {

    private final UserRepository userRepository;
    private final StructureRepository structureRepository;
    private final PasswordEncoder passwordEncoder;

    public User register(User user, Long structureId) {
        if (userRepository.existsByEmail(user.getEmail())) {
            throw new BadRequestException("Cet email est déjà utilisé.");
        }

        user.setPassword(passwordEncoder.encode(user.getPassword()));

        if (structureId != null) {
            Structure structure = structureRepository.findById(structureId)
                    .orElseThrow(() -> new BadRequestException("Structure introuvable."));
            user.setStructure(structure);
        }

        // Par défaut, un nouvel inscrit est un PROFESSIONNEL (l'admin crée les autres)
        if (user.getRole() == null) {
            user.setRole(Role.PROFESSIONNEL);
        }

        return userRepository.save(user);
    }

    public User findByEmail(String email) {
        return userRepository.findByEmail(email)
                .orElseThrow(() -> new BadRequestException("Utilisateur introuvable."));
    }
}