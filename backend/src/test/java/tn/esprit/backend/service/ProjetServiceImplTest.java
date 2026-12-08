package tn.esprit.backend.service;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import tn.esprit.backend.entity.Projet;
import tn.esprit.backend.repository.ProjetRepository;
import tn.esprit.backend.service.impl.ProjetServiceImpl;

import java.util.List;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
class ProjetServiceImplTest {

    @Mock
    ProjetRepository repository;
    @InjectMocks
    ProjetServiceImpl service;

    @Test
    void addAndUpdate_saveEntity() {
        Projet p = new Projet();
        when(repository.save(p)).thenReturn(p);

        assertSame(p, service.addProjet(p));
        assertSame(p, service.updateProjet(p));
        verify(repository, times(2)).save(p);
    }

    @Test
    void delete_delegates() {
        service.deleteProjet(1L);
        verify(repository).deleteById(1L);
    }

    @Test
    void getById_foundAndMissing() {
        Projet p = new Projet();
        when(repository.findById(1L)).thenReturn(Optional.of(p));
        when(repository.findById(2L)).thenReturn(Optional.empty());

        assertSame(p, service.getProjetById(1L));
        assertNull(service.getProjetById(2L));
    }

    @Test
    void getAll() {
        when(repository.findAll()).thenReturn(List.of(new Projet()));
        assertEquals(1, service.getAllProjets().size());
    }
}