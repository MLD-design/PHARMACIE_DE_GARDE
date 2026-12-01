package sn.pharmagarde.backend.service;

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
}
