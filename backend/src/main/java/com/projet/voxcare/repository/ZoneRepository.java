package com.projet.voxcare.repository;

import com.projet.voxcare.model.Zone;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;

public interface ZoneRepository extends JpaRepository<Zone, Long> {
    List<Zone> findByRegion(String region);
}