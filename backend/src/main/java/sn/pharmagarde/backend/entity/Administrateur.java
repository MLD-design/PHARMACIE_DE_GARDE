package sn.pharmagarde.backend.entity;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.MapsId;
import jakarta.persistence.OneToOne;
import jakarta.persistence.Table;

@Entity
@Table(name = "administrateur")
public class Administrateur {

    @Id
    @Column(name = "idAdmin")
    private Long idAdmin;

    @OneToOne
    @MapsId
    @JoinColumn(name = "idAdmin", referencedColumnName = "id")
    private Utilisateur utilisateur;

    protected Administrateur() {
    }

    public Long getIdAdmin() {
        return idAdmin;
    }

    public Utilisateur getUtilisateur() {
        return utilisateur;
    }

    public void setUtilisateur(Utilisateur utilisateur) {
        this.utilisateur = utilisateur;
    }
}
