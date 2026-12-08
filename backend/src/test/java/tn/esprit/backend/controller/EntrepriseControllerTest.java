package tn.esprit.backend.controller;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import tn.esprit.backend.dto.EntrepriseDTO;
import tn.esprit.backend.entity.Entreprise;
import tn.esprit.backend.service.IEntrepriseService;

import java.util.List;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
class EntrepriseControllerTest {

    @Mock
    IEntrepriseService service;
    @InjectMocks
    EntrepriseController controller;

    private static Entreprise entity() {
        Entreprise e = new Entreprise();
        e.setId(1L);
        e.setNom("Esprit");
        e.setAdresse("Tunis");
        return e;
    }

    @Test
    void add() {
        when(service.addEntreprise(any(Entreprise.class))).thenReturn(entity());

        EntrepriseDTO result = controller.addEntreprise(new EntrepriseDTO(null, "Esprit", "Tunis"));

        assertEquals(new EntrepriseDTO(1L, "Esprit", "Tunis"), result);
    }

    @Test
    void update() {
        when(service.updateEntreprise(any(Entreprise.class))).thenReturn(entity());
        assertEquals(1L, controller.updateEntreprise(new EntrepriseDTO(1L, "Esprit", "Tunis")).id());
    }

    @Test
    void delete() {
        controller.deleteEntreprise(1L);
        verify(service).deleteEntreprise(1L);
    }

    @Test
    void getById() {
        when(service.getEntrepriseById(1L)).thenReturn(entity());
        when(service.getEntrepriseById(2L)).thenReturn(null);

        assertEquals("Esprit", controller.getEntrepriseById(1L).nom());
        assertNull(controller.getEntrepriseById(2L));
    }

    @Test
    void getAll() {
        when(service.getAllEntreprises()).thenReturn(List.of(entity()));
        assertEquals(1, controller.getAllEntreprises().size());
    }
}