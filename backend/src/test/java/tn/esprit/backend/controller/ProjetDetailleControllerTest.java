package tn.esprit.backend.controller;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import tn.esprit.backend.dto.ProjetDetailleDTO;
import tn.esprit.backend.entity.Projet;
import tn.esprit.backend.entity.ProjetDetaille;
import tn.esprit.backend.service.IProjetDetailleService;

import java.time.LocalDate;
import java.util.List;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
class ProjetDetailleControllerTest {

    @Mock
    IProjetDetailleService service;
    @InjectMocks
    ProjetDetailleController controller;

    private static ProjetDetaille entity() {
        Projet projet = new Projet();
        projet.setId(9L);
        ProjetDetaille p = new ProjetDetaille();
        p.setId(1L);
        p.setDescription("desc");
        p.setTechnologie("Spring");
        p.setCoutProvisoire(100.0);
        p.setDateDebut(LocalDate.of(2026, 1, 1));
        p.setProjet(projet);
        return p;
    }

    private static ProjetDetailleDTO dto() {
        return new ProjetDetailleDTO(null, "desc", "Spring", 100.0, LocalDate.of(2026, 1, 1), 9L);
    }

    @Test
    void add() {
        when(service.addProjetDetaille(any(ProjetDetaille.class))).thenReturn(entity());
        ProjetDetailleDTO result = controller.addProjetDetaille(dto());
        assertEquals(1L, result.id());
        assertEquals(9L, result.projetId());
    }

    @Test
    void update() {
        when(service.updateProjetDetaille(any(ProjetDetaille.class))).thenReturn(entity());
        assertEquals("Spring", controller.updateProjetDetaille(dto()).technologie());
    }

    @Test
    void delete() {
        controller.deleteProjetDetaille(1L);
        verify(service).deleteProjetDetaille(1L);
    }

    @Test
    void getById() {
        when(service.getProjetDetailleById(1L)).thenReturn(entity());
        assertEquals("desc", controller.getProjetDetailleById(1L).description());
    }

    @Test
    void getAll_and_byProjet() {
        when(service.getAllProjetsDetailles()).thenReturn(List.of(entity()));
        when(service.getProjetDetaillesByProjet(9L)).thenReturn(List.of(entity(), entity()));

        assertEquals(1, controller.getAllProjetsDetailles().size());
        assertEquals(2, controller.getProjetDetaillesByProjet(9L).size());
    }

    @Test
    void assign() {
        when(service.assignProjetDetailleToProjet(1L, 9L)).thenReturn(entity());
        assertEquals(9L, controller.assignProjetDetailleToProjet(1L, 9L).projetId());
    }
}