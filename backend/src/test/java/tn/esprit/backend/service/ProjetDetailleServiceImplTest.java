package tn.esprit.backend.service;

import jakarta.persistence.EntityNotFoundException;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import tn.esprit.backend.entity.Projet;
import tn.esprit.backend.entity.ProjetDetaille;
import tn.esprit.backend.repository.ProjetDetailleRepository;
import tn.esprit.backend.repository.ProjetRepository;
import tn.esprit.backend.service.impl.ProjetDetailleServiceImpl;

import java.util.List;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
class ProjetDetailleServiceImplTest {

    @Mock
    ProjetDetailleRepository detailleRepository;
    @Mock
    ProjetRepository projetRepository;
    @InjectMocks
    ProjetDetailleServiceImpl service;

    @Test
    void addAndUpdate_saveEntity() {
        ProjetDetaille p = new ProjetDetaille();
        when(detailleRepository.save(p)).thenReturn(p);

        assertSame(p, service.addProjetDetaille(p));
        assertSame(p, service.updateProjetDetaille(p));
        verify(detailleRepository, times(2)).save(p);
    }

    @Test
    void delete_delegates() {
        service.deleteProjetDetaille(1L);
        verify(detailleRepository).deleteById(1L);
    }

    @Test
    void getById_foundAndMissing() {
        ProjetDetaille p = new ProjetDetaille();
        when(detailleRepository.findById(1L)).thenReturn(Optional.of(p));
        when(detailleRepository.findById(2L)).thenReturn(Optional.empty());

        assertSame(p, service.getProjetDetailleById(1L));
        assertNull(service.getProjetDetailleById(2L));
    }

    @Test
    void getAll_and_byProjet() {
        when(detailleRepository.findAll()).thenReturn(List.of(new ProjetDetaille()));
        when(detailleRepository.findByProjetId(5L)).thenReturn(List.of(new ProjetDetaille(), new ProjetDetaille()));

        assertEquals(1, service.getAllProjetsDetailles().size());
        assertEquals(2, service.getProjetDetaillesByProjet(5L).size());
    }

    @Test
    void assignToProjet_ok() {
        ProjetDetaille pd = new ProjetDetaille();
        Projet projet = new Projet();
        when(detailleRepository.findById(1L)).thenReturn(Optional.of(pd));
        when(projetRepository.findById(2L)).thenReturn(Optional.of(projet));
        when(detailleRepository.save(pd)).thenReturn(pd);

        assertSame(projet, service.assignProjetDetailleToProjet(1L, 2L).getProjet());
    }

    @Test
    void assignToProjet_detailleMissing() {
        when(detailleRepository.findById(1L)).thenReturn(Optional.empty());
        assertThrows(EntityNotFoundException.class, () -> service.assignProjetDetailleToProjet(1L, 2L));
    }

    @Test
    void assignToProjet_projetMissing() {
        when(detailleRepository.findById(1L)).thenReturn(Optional.of(new ProjetDetaille()));
        when(projetRepository.findById(2L)).thenReturn(Optional.empty());
        assertThrows(EntityNotFoundException.class, () -> service.assignProjetDetailleToProjet(1L, 2L));
    }
}