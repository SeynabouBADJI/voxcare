package com.projet.voxcare.model;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import java.util.List;

@Entity
@Data
@NoArgsConstructor
@AllArgsConstructor
public class Structure {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String nom;

    @Column(unique = true)
    private String ninea;

    @Enumerated(EnumType.STRING)
    private TypeStructure type;

    private String consortium; // Si applicable

    @OneToMany(mappedBy = "structure")
    private List<User> professionnels;
}