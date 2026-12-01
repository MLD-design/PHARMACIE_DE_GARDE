package sn.pharmagarde.backend.controller;

import java.util.List;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.RestController;

import sn.pharmagarde.backend.api.PharmaciesApi;
import sn.pharmagarde.backend.api.model.PharmacieDetail;
import sn.pharmagarde.backend.service.PharmacieService;

@RestController
public class PharmacieController implements PharmaciesApi {

    private final PharmacieService pharmacieService;

    public PharmacieController(PharmacieService pharmacieService) {
        this.pharmacieService = pharmacieService;
    }

    @Override
    public ResponseEntity<List<PharmacieDetail>> listerPharmacies(String zone) {
        List<PharmacieDetail> pharmacies = pharmacieService.listerPharmacies(zone);
        return ResponseEntity.ok(pharmacies);
    }

    @Override
    public ResponseEntity<PharmacieDetail> consulterDetailsPharmacie(Integer id) {
        PharmacieDetail pharmacie = pharmacieService.consulterDetailsPharmacie(id);
        return ResponseEntity.ok(pharmacie);
    }
}
