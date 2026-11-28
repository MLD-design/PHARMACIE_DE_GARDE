package sn.pharmagarde.backend.entity;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.MapsId;
import jakarta.persistence.OneToOne;
import jakarta.persistence.Table;

@Entity
@Table(name = "pharmacien")
public class Pharmacien {

    @Id
    @Column(name = "idPharmacien")
    private Long idPharmacien;

    @OneToOne
    @MapsId
    @JoinColumn(name = "idPharmacien", referencedColumnName = "id")
    private Utilisateur utilisateur;

    @OneToOne
    @JoinColumn(name = "idPharmacie", nullable = false, unique = true)
    private Pharmacie pharmacie;

    @Column(name = "tel", length = 20)
    private String telephone;

    protected Pharmacien() {
    }

    public Long getIdPharmacien() {
        return idPharmacien;
    }

    public Utilisateur getUtilisateur() {
        return utilisateur;
    }

    public void setUtilisateur(Utilisateur utilisateur) {
        this.utilisateur = utilisateur;
    }

    public Pharmacie getPharmacie() {
        return pharmacie;
    }

    public void setPharmacie(Pharmacie pharmacie) {
        this.pharmacie = pharmacie;
    }

    public String getTelephone() {
        return telephone;
    }

    public void setTelephone(String telephone) {
        this.telephone = telephone;
    }
}
