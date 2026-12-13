package com.church.church.model;
/**
 * Représente un événement, un culte ou une réunion planifiée au sein de la communauté.
 * <p>
 * Logique métier : Permet de structurer le calendrier liturgique et communautaire (cultes réguliers,
 * veillées, conférences) en précisant les horaires exacts avec fuseau horaire, le lieu physique ou virtuel,
 * le responsable de la cérémonie ainsi que le caractère récurrent de l'événement.
 * </p>
 */
import jakarta.persistence.*;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.*;
import java.time.OffsetDateTime;
import java.util.UUID;

@Entity
@Table(name = "activite")
@Getter @Setter @NoArgsConstructor @AllArgsConstructor @Builder
public class Activite {
    @Id
    @GeneratedValue(strategy = GenerationType.UUID)
    private UUID id;

    @NotBlank
    private String titre; // Ex: "Culte Dominical", "Veillée de Prière"

    @Column(columnDefinition = "TEXT")
    private String description;

    private String maitre_ceremonie;
    private String lieu; // Temple principal, annexe ou lien live

    @NotNull
    private OffsetDateTime debut;

    @NotNull
    private OffsetDateTime fin;

    @Builder.Default
    private boolean recurring = false;
}