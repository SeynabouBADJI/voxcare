package com.projet.voxcare.controller;

import com.projet.voxcare.model.Domaine;
import com.projet.voxcare.model.Langue;
import com.projet.voxcare.model.Zone;
import com.projet.voxcare.repository.DomaineRepository;
import com.projet.voxcare.repository.LangueRepository;
import com.projet.voxcare.repository.ZoneRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/admin/data")
@RequiredArgsConstructor
public class AdminDataController {

    private final LangueRepository langueRepository;
    private final DomaineRepository domaineRepository;
    private final ZoneRepository zoneRepository;

    @PostMapping("/langue")
    public Langue createLangue(@RequestBody Langue langue) {
        return langueRepository.save(langue);
    }

    @PostMapping("/domaine")
    public Domaine createDomaine(@RequestBody Domaine domaine) {
        return domaineRepository.save(domaine);
    }

    @PostMapping("/zone")
    public Zone createZone(@RequestBody Zone zone) {
        return zoneRepository.save(zone);
    }
}