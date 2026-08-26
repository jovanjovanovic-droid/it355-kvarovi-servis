package rs.it355.kvarovi.controller;

import com.fasterxml.jackson.databind.ObjectMapper;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.AutoConfigureMockMvc;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.security.test.context.support.WithMockUser;
import org.springframework.test.web.servlet.MockMvc;
import rs.it355.kvarovi.model.Oprema;

import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.*;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;

/**
 * Integracioni testovi za OpremaController — proveravaju REST endpointe
 * zajedno sa Spring Security RBAC pravilima (@WithMockUser simulira
 * ulogovanog korisnika sa određenom ulogom, bez potrebe za pravim JWT tokenom).
 */
@SpringBootTest
@AutoConfigureMockMvc
class OpremaControllerTest {

    @Autowired
    private MockMvc mockMvc;

    @Autowired
    private ObjectMapper objectMapper;

    @Test
    @WithMockUser(username = "student1", roles = "KORISNIK")
    void listaOpreme_dostupnaSvakomAutentifikovanomKorisniku() throws Exception {
        mockMvc.perform(get("/api/oprema"))
                .andExpect(status().isOk());
    }

    @Test
    void listaOpreme_bezAutentifikacije_vracaUnauthorized() throws Exception {
        mockMvc.perform(get("/api/oprema"))
                .andExpect(status().isUnauthorized());
    }

    @Test
    @WithMockUser(username = "admin", roles = "ADMIN")
    void dodavanjeOpreme_kaoAdmin_uspesno() throws Exception {
        Oprema nova = new Oprema("Test uređaj", "Test tip", "Test lokacija", "INV-TEST-1");

        mockMvc.perform(post("/api/oprema")
                        .contentType("application/json")
                        .content(objectMapper.writeValueAsString(nova)))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.naziv").value("Test uređaj"));
    }

    @Test
    @WithMockUser(username = "student1", roles = "KORISNIK")
    void dodavanjeOpreme_kaoObicanKorisnik_zabranjenoZbogRBAC() throws Exception {
        Oprema nova = new Oprema("Test uređaj", "Test tip", "Test lokacija", "INV-TEST-2");

        mockMvc.perform(post("/api/oprema")
                        .contentType("application/json")
                        .content(objectMapper.writeValueAsString(nova)))
                .andExpect(status().isForbidden());
    }
}
