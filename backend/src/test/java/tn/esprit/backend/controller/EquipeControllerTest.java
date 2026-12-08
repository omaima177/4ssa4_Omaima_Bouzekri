package tn.esprit.backend.controller;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.ArgumentCaptor;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import tn.esprit.backend.dto.EntrepriseDTO;
import tn.esprit.backend.dto.EquipeDTO;
import tn.esprit.backend.entity.Entreprise;
import tn.esprit.backend.entity.Equipe;
import tn.esprit.backend.service.IEquipeService;

import java.util.List;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
class EquipeControllerTest {

    @Mock
    IEquipeService service;
    @InjectMocks
    EquipeController controller;

    private static Equipe entity() {
        Entreprise ent = new Entreprise();
        ent.setId(5L);
        ent.setNom("ACME");
        Equipe e = new Equipe();
        e.setId(1L);
        e.setNom("Alpha");
        e.setSpecialite("Java");
        e.setEntreprise(ent);
        return e;
    }

    @Test
    void add_mapsDtoToEntityAndBack() {
        when(service.addEquipe(any(Equipe.class))).thenReturn(entity());

        EquipeDTO result = controller.addEquipe(
                new EquipeDTO(null, "Alpha", "Java", new EntrepriseDTO(5L, "ignoré", "ignoré")));

        ArgumentCaptor<Equipe> captor = ArgumentCaptor.forClass(Equipe.class);
        verify(service).addEquipe(captor.capture());
        assertEquals(5L, captor.getValue().getEntreprise().getId());
        assertNull(captor.getValue().getEntreprise().getNom());
        assertEquals("ACME", result.entreprise().nom());
    }

    @Test
    void update() {
        when(service.updateEquipe(any(Equipe.class))).thenReturn(entity());
        assertEquals(1L, controller.updateEquipe(new EquipeDTO(1L, "Alpha", "Java", null)).id());
    }

    @Test
    void delete() {
        controller.deleteEquipe(1L);
        verify(service).deleteEquipe(1L);
    }

    @Test
    void getById() {
        when(service.getEquipeById(1L)).thenReturn(entity());
        assertEquals("Alpha", controller.getEquipeById(1L).nom());
    }

    @Test
    void getAll_and_byEntreprise() {
        when(service.getAllEquipes()).thenReturn(List.of(entity()));
        when(service.getEquipesByEntreprise(5L)).thenReturn(List.of(entity(), entity()));

        assertEquals(1, controller.getAllEquipes().size());
        assertEquals(2, controller.getEquipesByEntreprise(5L).size());
    }

    @Test
    void assign() {
        when(service.assignEquipeToEntreprise(1L, 5L)).thenReturn(entity());
        when(service.assignEquipeToProjet(1L, 9L)).thenReturn(entity());

        assertEquals(5L, controller.assignEquipeToEntreprise(1L, 5L).entreprise().id());
        assertEquals(1L, controller.assignEquipeToProjet(1L, 9L).id());
    }
}