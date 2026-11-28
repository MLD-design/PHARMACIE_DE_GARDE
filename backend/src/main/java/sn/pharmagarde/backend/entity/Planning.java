package sn.pharmagarde.backend.entity;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.FetchType;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.Table;
import java.time.LocalDateTime;

@Entity
@Table(name = "planning")
public class Planning {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "idPlanning")
    private Long idPlanning;

    @Column(name = "mois", nullable = false, columnDefinition = "TINYINT UNSIGNED")
    private Short mois;

    @Column(name = "annee", nullable = false)
    private Short annee;

    @Column(
        name = "dateCreation",
        nullable = false,
        insertable = false,
        updatable = false
    )
    private LocalDateTime dateCreation;

    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(name = "idAdmin", nullable = false)
    private Administrateur administrateur;

    protected Planning() {
    }

    public Long getIdPlanning() {
        return idPlanning;
    }

    public Short getMois() {
        return mois;
    }

    public void setMois(Short mois) {
        this.mois = mois;
    }

    public Short getAnnee() {
        return annee;
    }

    public void setAnnee(Short annee) {
        this.annee = annee;
    }

    public LocalDateTime getDateCreation() {
        return dateCreation;
    }

    public Administrateur getAdministrateur() {
        return administrateur;
    }

    public void setAdministrateur(Administrateur administrateur) {
        this.administrateur = administrateur;
    }
}
