package com.projet.voxcare.controller;

import com.projet.voxcare.model.Domaine;
import com.projet.voxcare.model.Langue;
import com.projet.voxcare.model.Zone;
import com.projet.voxcare.repository.DomaineRepository;
import com.projet.voxcare.repository.LangueRepository;
import com.projet.voxcare.repository.ZoneRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/public/data")
@CrossOrigin(origins = "http://localhost:4200")
@RequiredArgsConstructor
public class PublicDataController {

    private final DomaineRepository domaineRepository;
    private final LangueRepository langueRepository;
    private final ZoneRepository zoneRepository;

    @GetMapping("/domaines")
    public List<Domaine> getDomaines() {
        return domaineRepository.findAll();
    }

    @GetMapping("/langues")
    public List<Langue> getLangues() {
        return langueRepository.findAll();
    }

    @GetMapping("/zones")
    public List<Zone> getZones() {
        return zoneRepository.findAll();
    }
}