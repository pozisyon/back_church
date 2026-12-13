package com.church.church.model;



/**
 * Représente une transaction financière (dîme, offrande ou contribution à un projet) effectuée par un fidèle.
 * <p>
 * Logique métier : Assure la traçabilité complète du cycle de vie d'un paiement numérique (MonCash, NatCash, carte),
 * depuis l'initiation de la commande jusqu'à la confirmation asynchrone par le fournisseur de paiement (webhook),
 * tout en garantissant l'idempotence via une référence de commande unique.
 * </p>
 */


import jakarta.persistence.*;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;
import lombok.*;

import java.math.BigDecimal;
import java.time.Instant;
import java.util.UUID;



@Entity
@Table(name = "don")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class Don {

    @Id
    @GeneratedValue(strategy = GenerationType.UUID)
    private UUID id;

    @NotBlank
    @Column(unique = true, nullable = false)
    private String orderReference;

    @NotNull
    @Positive
    @Column(precision = 12, scale = 2, nullable = false)
    private BigDecimal montant;

    @NotBlank
    @Column(length = 3, nullable = false)
    @Builder.Default
    private String monnaie = "HTG";

    @NotBlank
    @Column(nullable = false)
    private String categorie;

    private String nomDonneur;

    private String telephoneDonneur;

    @NotNull
    @Enumerated(EnumType.STRING)
    @Column(nullable = false)
    private Enums.PaymentMethod methodePaiement;

    @NotNull
    @Enumerated(EnumType.STRING)
    @Column(nullable = false)
    @Builder.Default
    private Enums.DonationStatus status = Enums.DonationStatus.PENDING;

    private String providerTransactionId;

    @Column(nullable = false, updatable = false)
    private Instant createdAt;

    private Instant completedAt;

    @PrePersist
    protected void onCreate() {
        if (this.createdAt == null) {
            this.createdAt = Instant.now();
        }
    }
}