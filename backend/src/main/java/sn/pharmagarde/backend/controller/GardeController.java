package sn.pharmagarde.backend.controller;

import java.util.List;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.RestController;

import sn.pharmagarde.backend.api.GardesApi;
import sn.pharmagarde.backend.api.model.GardeEnCours;
import sn.pharmagarde.backend.service.GardeService;

@RestController
public class GardeController implements GardesApi {

    private final GardeService gardeService;

    public GardeController(GardeService gardeService) {
        this.gardeService = gardeService;
    }

    @Override
    public ResponseEntity<List<GardeEnCours>> listerGardesEnCours() {
        List<GardeEnCours> gardes = gardeService.listerGardesEnCours();

        return ResponseEntity.ok(gardes);
    }
}