package tn.esprit.backend.service;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import tn.esprit.backend.entity.Entreprise;
import tn.esprit.backend.repository.EntrepriseRepository;
import tn.esprit.backend.service.impl.EntrepriseServiceImpl;

import java.util.List;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
class EntrepriseServiceImplTest {

    @Mock
    EntrepriseRepository repository;
    @InjectMocks
    EntrepriseServiceImpl service;

    @Test
    void addAndUpdate_saveEntity() {
        Entreprise e = new Entreprise();
        when(repository.save(e)).thenReturn(e);

        assertSame(e, service.addEntreprise(e));
        assertSame(e, service.updateEntreprise(e));
        verify(repository, times(2)).save(e);
    }

    @Test
    void delete_delegates() {
        service.deleteEntreprise(1L);
        verify(repository).deleteById(1L);
    }

    @Test
    void getById_foundAndMissing() {
        Entreprise e = new Entreprise();
        when(repository.findById(1L)).thenReturn(Optional.of(e));
        when(repository.findById(2L)).thenReturn(Optional.empty());

        assertSame(e, service.getEntrepriseById(1L));
        assertNull(service.getEntrepriseById(2L));
    }

    @Test
    void getAll() {
        when(repository.findAll()).thenReturn(List.of(new Entreprise(), new Entreprise()));
        assertEquals(2, service.getAllEntreprises().size());
    }
}