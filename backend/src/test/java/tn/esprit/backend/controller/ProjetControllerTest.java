package tn.esprit.backend.controller;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import tn.esprit.backend.dto.ProjetDTO;
import tn.esprit.backend.entity.Projet;
import tn.esprit.backend.service.IProjetService;

import java.util.List;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
class ProjetControllerTest {

    @Mock
    IProjetService service;
    @InjectMocks
    ProjetController controller;

    private static Projet entity() {
        Projet p = new Projet();
        p.setId(1L);
        p.setSujet("Gestion");
        return p;
    }

    @Test
    void add() {
        when(service.addProjet(any(Projet.class))).thenReturn(entity());
        assertEquals(new ProjetDTO(1L, "Gestion"), controller.addProjet(new ProjetDTO(null, "Gestion")));
    }

    @Test
    void update() {
        when(service.updateProjet(any(Projet.class))).thenReturn(entity());
        assertEquals("Gestion", controller.updateProjet(new ProjetDTO(1L, "Gestion")).sujet());
    }

    @Test
    void delete() {
        controller.deleteProjet(1L);
        verify(service).deleteProjet(1L);
    }

    @Test
    void getById() {
        when(service.getProjetById(1L)).thenReturn(entity());
        assertEquals(1L, controller.getProjetById(1L).id());
    }

    @Test
    void getAll() {
        when(service.getAllProjets()).thenReturn(List.of(entity(), entity()));
        assertEquals(2, controller.getAllProjets().size());
    }
}