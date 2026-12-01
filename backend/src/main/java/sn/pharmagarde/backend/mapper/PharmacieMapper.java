package sn.pharmagarde.backend.mapper;

import org.springframework.stereotype.Component;

import sn.pharmagarde.backend.api.model.PharmacieDetail;
import sn.pharmagarde.backend.entity.Pharmacie;

@Component
public class PharmacieMapper {

    public PharmacieDetail versPharmacieDetail(Pharmacie pharmacie) {
        if (pharmacie == null) {
            throw new IllegalArgumentException(
                "La pharmacie ne doit pas être null."
            );
        }

        PharmacieDetail detail = new PharmacieDetail(
            pharmacie.getIdPharmacie(),
            pharmacie.getNom(),
            pharmacie.getAdresse()
        );

        detail.setTelephone(pharmacie.getTelephone());

        detail.setLatitude(
            pharmacie.getLatitude() == null
                ? null
                : pharmacie.getLatitude().doubleValue()
        );

        detail.setLongitude(
            pharmacie.getLongitude() == null
                ? null
                : pharmacie.getLongitude().doubleValue()
        );

        return detail;
    }
}
