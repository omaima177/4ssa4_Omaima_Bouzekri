package tn.esprit.backend.service;

import jakarta.persistence.EntityNotFoundException;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import tn.esprit.backend.entity.Entreprise;
import tn.esprit.backend.entity.Equipe;
import tn.esprit.backend.entity.Projet;
import tn.esprit.backend.repository.EntrepriseRepository;
import tn.esprit.backend.repository.EquipeRepository;
import tn.esprit.backend.repository.ProjetRepository;
import tn.esprit.backend.service.impl.EquipeServiceImpl;

import java.util.List;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
class EquipeServiceImplTest {

    @Mock
    EquipeRepository equipeRepository;
    @Mock
    EntrepriseRepository entrepriseRepository;
    @Mock
    ProjetRepository projetRepository;
    @InjectMocks
    EquipeServiceImpl service;

    @Test
    void addAndUpdate_saveEntity() {
        Equipe e = new Equipe();
        when(equipeRepository.save(e)).thenReturn(e);

        assertSame(e, service.addEquipe(e));
        assertSame(e, service.updateEquipe(e));
        verify(equipeRepository, times(2)).save(e);
    }

    @Test
    void delete_delegates() {
        service.deleteEquipe(1L);
        verify(equipeRepository).deleteById(1L);
    }

    @Test
    void getById_foundAndMissing() {
        Equipe e = new Equipe();
        when(equipeRepository.findById(1L)).thenReturn(Optional.of(e));
        when(equipeRepository.findById(2L)).thenReturn(Optional.empty());

        assertSame(e, service.getEquipeById(1L));
        assertNull(service.getEquipeById(2L));
    }

    @Test
    void getAll_and_byEntreprise() {
        when(equipeRepository.findAll()).thenReturn(List.of(new Equipe()));
        when(equipeRepository.findByEntrepriseId(7L)).thenReturn(List.of(new Equipe(), new Equipe()));

        assertEquals(1, service.getAllEquipes().size());
        assertEquals(2, service.getEquipesByEntreprise(7L).size());
    }

    @Test
    void assignToEntreprise_ok() {
        Equipe eq = new Equipe();
        Entreprise ent = new Entreprise();
        when(equipeRepository.findById(1L)).thenReturn(Optional.of(eq));
        when(entrepriseRepository.findById(2L)).thenReturn(Optional.of(ent));
        when(equipeRepository.save(eq)).thenReturn(eq);

        Equipe result = service.assignEquipeToEntreprise(1L, 2L);

        assertSame(ent, result.getEntreprise());
    }

    @Test
    void assignToEntreprise_equipeMissing() {
        when(equipeRepository.findById(1L)).thenReturn(Optional.empty());
        assertThrows(EntityNotFoundException.class, () -> service.assignEquipeToEntreprise(1L, 2L));
        verify(equipeRepository, never()).save(any());
    }

    @Test
    void assignToEntreprise_entrepriseMissing() {
        when(equipeRepository.findById(1L)).thenReturn(Optional.of(new Equipe()));
        when(entrepriseRepository.findById(2L)).thenReturn(Optional.empty());
        assertThrows(EntityNotFoundException.class, () -> service.assignEquipeToEntreprise(1L, 2L));
    }

    @Test
    void assignToProjet_ok() {
        Equipe eq = new Equipe();
        Projet projet = new Projet();
        when(equipeRepository.findById(1L)).thenReturn(Optional.of(eq));
        when(projetRepository.findById(3L)).thenReturn(Optional.of(projet));
        when(equipeRepository.save(eq)).thenReturn(eq);

        Equipe result = service.assignEquipeToProjet(1L, 3L);

        assertTrue(result.getProjets().contains(projet));
    }

    @Test
    void assignToProjet_equipeMissing() {
        when(equipeRepository.findById(1L)).thenReturn(Optional.empty());
        assertThrows(EntityNotFoundException.class, () -> service.assignEquipeToProjet(1L, 3L));
    }

    @Test
    void assignToProjet_projetMissing() {
        when(equipeRepository.findById(1L)).thenReturn(Optional.of(new Equipe()));
        when(projetRepository.findById(3L)).thenReturn(Optional.empty());
        assertThrows(EntityNotFoundException.class, () -> service.assignEquipeToProjet(1L, 3L));
    }
}