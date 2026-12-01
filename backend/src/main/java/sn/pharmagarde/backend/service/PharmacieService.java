package sn.pharmagarde.backend.service;

import java.util.List;

import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;

import sn.pharmagarde.backend.api.model.PharmacieDetail;
import sn.pharmagarde.backend.entity.Pharmacie;
import sn.pharmagarde.backend.mapper.PharmacieMapper;
import sn.pharmagarde.backend.repository.PharmacieRepository;

@Service
public class PharmacieService {

    private final PharmacieRepository pharmacieRepository;
    private final PharmacieMapper pharmacieMapper;

    public PharmacieService(
            PharmacieRepository pharmacieRepository,
            PharmacieMapper pharmacieMapper) {
        this.pharmacieRepository = pharmacieRepository;
        this.pharmacieMapper = pharmacieMapper;
    }

    public PharmacieDetail consulterDetailsPharmacie(Integer id) {
        Pharmacie pharmacie = pharmacieRepository.findById(id)
            .orElseThrow(() -> new ResponseStatusException(
                HttpStatus.NOT_FOUND,
                "Aucune pharmacie ne correspond à cet identifiant."
            ));

        return pharmacieMapper.versPharmacieDetail(pharmacie);
    }

    public List<PharmacieDetail> listerPharmacies(String zone) {
        List<Pharmacie> pharmacies;

        if (zone == null) {
            pharmacies = pharmacieRepository.findAll();
        } else if ("Yeumbeul".equalsIgnoreCase(zone.trim())) {
            pharmacies = pharmacieRepository
                .findByAdresseContainingIgnoreCaseOrAdresseContainingIgnoreCase(
                    "Yeumbeul",
                    "Bene Baraque"
                );
        } else if ("Malika".equalsIgnoreCase(zone.trim())) {
            pharmacies = pharmacieRepository
                .findByAdresseContainingIgnoreCase("Malika");
        } else {
            throw new ResponseStatusException(
                HttpStatus.BAD_REQUEST,
                "Zone invalide. Les zones autorisées sont Yeumbeul et Malika."
            );
        }

        return pharmacies.stream()
            .map(pharmacieMapper::versPharmacieDetail)
            .toList();
    }
}
