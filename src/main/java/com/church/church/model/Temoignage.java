package com.church.church.model;
/**
 * Représente un récit ou partage d'expérience spirituelle soumis par un membre de la communauté.
 * <p>
 * Logique métier : Encadre la publication des témoignages avec un flux de modération préalable
 * (statut {@code PENDING} par défaut avant approbation par un responsable) et protège la vie privée
 * du rédacteur grâce à une option d'anonymisation à l'affichage public.
 * </p>
 */

import java.time.Instant;
import java.util.UUID;
import jakarta.persistence.*;
import lombok.*;
import jakarta.validation.constraints.NotBlank;

@Entity
@Table (name ="temoignage")
@Getter @Setter @NoArgsConstructor @AllArgsConstructor @Builder
public class Temoignage{
    @Id
    @GeneratedValue(strategy = GenerationType.UUID)
    private UUID id;

    @NotBlank
    private String titre;

    @NotBlank
    @Column(columnDefinition = "TEXT" , nullable=false)
    private String contenu;

    @NotBlank
    private String nomAuteur;

    @Builder.Default
    private boolean anonyme = false;

    @Enumerated(EnumType.STRING)
    @Column(nullable = false)
    @Builder.Default
    private Enums.TestimonyStatus status = Enums.TestimonyStatus.PENDING;

    @Column(nullable = false, updatable = false)
    @Builder.Default
    private Instant createdAt = Instant.now();

}

