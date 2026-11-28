package sn.pharmagarde.backend.entity;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.MapsId;
import jakarta.persistence.OneToOne;
import jakarta.persistence.Table;

@Entity
@Table(name = "citoyen")
public class Citoyen {

    @Id
    @Column(name = "idCitoyen")
    private Long idCitoyen;

    @OneToOne
    @MapsId
    @JoinColumn(name = "idCitoyen", referencedColumnName = "id")
    private Utilisateur utilisateur;

    protected Citoyen() {
    }

    public Long getIdCitoyen() {
        return idCitoyen;
    }

    public Utilisateur getUtilisateur() {
        return utilisateur;
    }

    public void setUtilisateur(Utilisateur utilisateur) {
        this.utilisateur = utilisateur;
    }
}
