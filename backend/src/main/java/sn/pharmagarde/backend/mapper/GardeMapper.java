package sn.pharmagarde.backend.mapper;

import java.time.LocalDateTime;
import java.time.ZoneOffset;


import org.springframework.stereotype.Component;

import sn.pharmagarde.backend.api.model.GardeEnCours;
import sn.pharmagarde.backend.api.model.PharmacieResume;
import sn.pharmagarde.backend.entity.Garde;
import sn.pharmagarde.backend.entity.Pharmacie;
import sn.pharmagarde.backend.entity.StatutGarde;

@Component
public class GardeMapper {

    public GardeEnCours versGardeEnCours(Garde garde) {
        if (garde == null) {
            throw new IllegalArgumentException("La garde ne doit pas être null.");
        }

        if (garde.getStatut() != StatutGarde.EN_COURS) {
            throw new IllegalArgumentException(
                "Seules les gardes avec le statut EN_COURS peuvent être converties."
            );
        }

        return new GardeEnCours(
            GardeEnCours.StatutEnum.EN_COURS,
            versOffsetDateTime(garde.getDateDebut()),
            versOffsetDateTime(garde.getDateFin()),
            versPharmacieResume(garde.getPharmacie())
        );
    }

    private PharmacieResume versPharmacieResume(Pharmacie pharmacie) {
        if (pharmacie == null) {
            throw new IllegalArgumentException("La pharmacie ne doit pas être null.");
        }

        PharmacieResume resume = new PharmacieResume(
            pharmacie.getNom(),
            pharmacie.getAdresse()
        );

       resume.setTelephone(pharmacie.getTelephone());

    resume.setLatitude(
    pharmacie.getLatitude() == null
        ? null
        : pharmacie.getLatitude().doubleValue()
                    );

    resume.setLongitude(
    pharmacie.getLongitude() == null
        ? null
        : pharmacie.getLongitude().doubleValue()
    );

        return resume;
    }

    private java.time.OffsetDateTime versOffsetDateTime(LocalDateTime date) {
        if (date == null) {
            throw new IllegalArgumentException("La date ne doit pas être null.");
        }

        return date.atOffset(ZoneOffset.UTC);
    }
}
