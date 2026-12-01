
package sn.pharmagarde.backend;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.webmvc.test.autoconfigure.AutoConfigureMockMvc;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.test.context.ActiveProfiles;
import org.springframework.test.web.servlet.MockMvc;

import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.jsonPath;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

@SpringBootTest
@AutoConfigureMockMvc
@ActiveProfiles("test")
class PharmacieControllerIntegrationTests {

    @Autowired
    private MockMvc mockMvc;

    @Autowired
    private JdbcTemplate jdbcTemplate;

    @BeforeEach
    void preparerDonnees() {
        jdbcTemplate.update("DELETE FROM pharmacie");

        insererPharmacie(
            1, "Pharmacie Test Yeumbeul",
            "Yeumbeul, Dakar, Senegal"
        );

        insererPharmacie(
            2, "Pharmacie Test Malika",
            "Malika, Dakar, Senegal"
        );

        insererPharmacie(
            3, "Pharmacie Test Bene Baraque",
            "Bene Baraque, Dakar, Senegal"
        );

        insererPharmacie(
            4, "Pharmacie Test Yeumbeul Sud",
            "Yeumbeul Sud, Dakar, Senegal"
        );

        insererPharmacie(
            5, "Pharmacie Test Malika Nord",
            "Malika, Dakar, Senegal"
        );
    }

    private void insererPharmacie(
            int id,
            String nom,
            String adresse) {

        jdbcTemplate.update(
            """
            INSERT INTO pharmacie
                (idPharmacie, nom, adresse, tel, longitude, latitude)
            VALUES (?, ?, ?, ?, ?, ?)
            """,
            id,
            nom,
            adresse,
            "770000000",
            -17.3890000,
            14.7810000
        );
    }

    @Test
    void listerToutesLesPharmaciesSansFiltre() throws Exception {
        mockMvc.perform(get("/api/v1/pharmacies"))
            .andExpect(status().isOk())
            .andExpect(jsonPath("$.length()").value(5));
    }

    @Test
    void filtrerLesPharmaciesDeYeumbeul() throws Exception {
        mockMvc.perform(
                get("/api/v1/pharmacies")
                    .param("zone", "Yeumbeul")
            )
            .andExpect(status().isOk())
            .andExpect(jsonPath("$.length()").value(3))
            .andExpect(jsonPath("$[*].nom")
                .value(org.hamcrest.Matchers.hasItems(
                    "Pharmacie Test Yeumbeul",
                    "Pharmacie Test Bene Baraque",
                    "Pharmacie Test Yeumbeul Sud"
                )));
    }

    @Test
    void filtrerLesPharmaciesDeMalika() throws Exception {
        mockMvc.perform(
                get("/api/v1/pharmacies")
                    .param("zone", "Malika")
            )
            .andExpect(status().isOk())
            .andExpect(jsonPath("$.length()").value(2))
            .andExpect(jsonPath("$[*].nom")
                .value(org.hamcrest.Matchers.hasItems(
                    "Pharmacie Test Malika",
                    "Pharmacie Test Malika Nord"
                )));
    }

    @Test
    void rejeterUneZoneInvalide() throws Exception {
        mockMvc.perform(
                get("/api/v1/pharmacies")
                    .param("zone", "Invalide")
            )
            .andExpect(status().isBadRequest());
    }
}
