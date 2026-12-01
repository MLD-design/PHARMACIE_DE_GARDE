package sn.pharmagarde.backend.entity;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import java.math.BigDecimal;

@Entity
@Table(name = "pharmacie")
public class Pharmacie {

    @Id
    @Column(name = "idPharmacie")
    private Integer idPharmacie;

    @Column(name = "nom", length = 254)
    private String nom;

    @Column(name = "adresse", length = 254)
    private String adresse;

    @Column(name = "tel", length = 254)
    private String telephone;

    @Column(name = "longitude", precision = 10, scale = 7)
    private BigDecimal longitude;

    @Column(name = "latitude", precision = 10, scale = 7)
    private BigDecimal latitude;

    protected Pharmacie() {
    }

    public Integer getIdPharmacie() {
        return idPharmacie;
    }

    public void setIdPharmacie(Integer idPharmacie) {
        this.idPharmacie = idPharmacie;
    }

    public String getNom() {
        return nom;
    }

    public void setNom(String nom) {
        this.nom = nom;
    }

    public String getAdresse() {
        return adresse;
    }

    public void setAdresse(String adresse) {
        this.adresse = adresse;
    }

    public String getTelephone() {
        return telephone;
    }

    public void setTelephone(String telephone) {
        this.telephone = telephone;
    }

    public BigDecimal getLongitude() {
        return longitude;
    }

    public void setLongitude(BigDecimal longitude) {
        this.longitude = longitude;
    }

    public BigDecimal getLatitude() {
        return latitude;
    }

    public void setLatitude(BigDecimal latitude) {
        this.latitude = latitude;
    }
}
