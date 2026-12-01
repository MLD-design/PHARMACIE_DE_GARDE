package sn.pharmagarde.backend.entity;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import jakarta.persistence.FetchType;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.Table;
import java.time.LocalDateTime;

@Entity
@Table(name = "permutationgarde")
public class PermutationGarde {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "idPermutation")
    private Long idPermutation;

    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(name = "idGarde", nullable = false)
    private Garde garde;

    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(name = "idPharmacien", nullable = false)
    private Pharmacien pharmacien;

    @Column(
        name = "dateDemande",
        nullable = false,
        insertable = false,
        updatable = false
    )
    private LocalDateTime dateDemande;

    @Enumerated(EnumType.STRING)
    @Column(name = "statut", nullable = false)
    private StatutPermutation statut;

    @Column(name = "motif", length = 500)
    private String motif;

    protected PermutationGarde() {
    }

    public Long getIdPermutation() {
        return idPermutation;
    }

    public Garde getGarde() {
        return garde;
    }

    public void setGarde(Garde garde) {
        this.garde = garde;
    }

    public Pharmacien getPharmacien() {
        return pharmacien;
    }

    public void setPharmacien(Pharmacien pharmacien) {
        this.pharmacien = pharmacien;
    }

    public LocalDateTime getDateDemande() {
        return dateDemande;
    }

    public StatutPermutation getStatut() {
        return statut;
    }

    public void setStatut(StatutPermutation statut) {
        this.statut = statut;
    }

    public String getMotif() {
        return motif;
    }

    public void setMotif(String motif) {
        this.motif = motif;
    }
}
