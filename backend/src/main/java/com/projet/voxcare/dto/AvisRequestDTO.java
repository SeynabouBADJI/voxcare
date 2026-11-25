package com.projet.voxcare.dto;

import lombok.Data;

@Data
public class AvisRequestDTO
 {
    private int noteAccessibilite;
    private int noteUtilite;
    private int noteImpactPositif;
    private int noteImpactNegatif;
    private int noteImpressionGenerale;
    private int noteRecommandation;
    private String commentaire;
}