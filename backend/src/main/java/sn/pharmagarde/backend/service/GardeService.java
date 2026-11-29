package sn.pharmagarde.backend.service;

import java.util.List;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import sn.pharmagarde.backend.api.model.GardeEnCours;
import sn.pharmagarde.backend.entity.StatutGarde;
import sn.pharmagarde.backend.mapper.GardeMapper;
import sn.pharmagarde.backend.repository.GardeRepository;

@Service
public class GardeService {

    private final GardeRepository gardeRepository;
    private final GardeMapper gardeMapper;

    public GardeService(
        GardeRepository gardeRepository,
        GardeMapper gardeMapper
    ) {
        this.gardeRepository = gardeRepository;
        this.gardeMapper = gardeMapper;
    }

    @Transactional(readOnly = true)
    public List<GardeEnCours> listerGardesEnCours() {
        return gardeRepository
            .trouverParStatutAvecPharmacie(StatutGarde.EN_COURS)
            .stream()
            .map(gardeMapper::versGardeEnCours)
            .toList();
    }
}
