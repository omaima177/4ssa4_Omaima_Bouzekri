package tn.esprit.backend.mapper;

import org.junit.jupiter.api.Test;
import tn.esprit.backend.dto.EntrepriseDTO;
import tn.esprit.backend.dto.EquipeDTO;
import tn.esprit.backend.dto.ProjetDTO;
import tn.esprit.backend.dto.ProjetDetailleDTO;
import tn.esprit.backend.entity.Entreprise;
import tn.esprit.backend.entity.Equipe;
import tn.esprit.backend.entity.Projet;
import tn.esprit.backend.entity.ProjetDetaille;

import java.time.LocalDate;
import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

class DtoMapperTest {

    @Test
    void entreprise_roundTrip() {
        Entreprise e = new Entreprise();
        e.setId(1L);
        e.setNom("Esprit");
        e.setAdresse("Tunis");

        EntrepriseDTO dto = DtoMapper.toDto(e);
        assertEquals(new EntrepriseDTO(1L, "Esprit", "Tunis"), dto);

        Entreprise back = DtoMapper.toEntity(dto);
        assertEquals(1L, back.getId());
        assertEquals("Esprit", back.getNom());
        assertEquals("Tunis", back.getAdresse());
        assertEquals(1, DtoMapper.toEntrepriseDtos(List.of(e)).size());
    }

    @Test
    void equipe_withEntreprise() {
        Entreprise ent = new Entreprise();
        ent.setId(5L);
        ent.setNom("ACME");
        Equipe eq = new Equipe();
        eq.setId(2L);
        eq.setNom("Alpha");
        eq.setSpecialite("Java");
        eq.setEntreprise(ent);

        EquipeDTO dto = DtoMapper.toDto(eq);
        assertEquals("Alpha", dto.nom());
        assertEquals(5L, dto.entreprise().id());

        Equipe back = DtoMapper.toEntity(dto);
        assertEquals("Java", back.getSpecialite());
        assertEquals(5L, back.getEntreprise().getId());
        assertNull(back.getEntreprise().getNom(), "seul l'id de l'entreprise est repris");
        assertEquals(1, DtoMapper.toEquipeDtos(List.of(eq)).size());
    }

    @Test
    void equipe_withoutEntreprise() {
        Equipe eq = new Equipe();
        eq.setNom("Beta");
        assertNull(DtoMapper.toDto(eq).entreprise());

        assertNull(DtoMapper.toEntity(new EquipeDTO(1L, "x", "y", null)).getEntreprise());
        assertNull(DtoMapper.toEntity(new EquipeDTO(1L, "x", "y", new EntrepriseDTO(null, "n", "a"))).getEntreprise());
    }

    @Test
    void projet_roundTrip() {
        Projet p = new Projet();
        p.setId(3L);
        p.setSujet("Gestion");

        ProjetDTO dto = DtoMapper.toDto(p);
        assertEquals(new ProjetDTO(3L, "Gestion"), dto);
        assertEquals("Gestion", DtoMapper.toEntity(dto).getSujet());
        assertEquals(1, DtoMapper.toProjetDtos(List.of(p)).size());
    }

    @Test
    void projetDetaille_roundTrip() {
        Projet p = new Projet();
        p.setId(9L);
        ProjetDetaille pd = new ProjetDetaille();
        pd.setId(4L);
        pd.setDescription("desc");
        pd.setTechnologie("Spring");
        pd.setCoutProvisoire(1500.5);
        pd.setDateDebut(LocalDate.of(2026, 1, 15));
        pd.setProjet(p);

        ProjetDetailleDTO dto = DtoMapper.toDto(pd);
        assertEquals(9L, dto.projetId());
        assertEquals(1500.5, dto.coutProvisoire());

        ProjetDetaille back = DtoMapper.toEntity(dto);
        assertEquals("Spring", back.getTechnologie());
        assertEquals(LocalDate.of(2026, 1, 15), back.getDateDebut());
        assertEquals(9L, back.getProjet().getId());
        assertEquals(1, DtoMapper.toProjetDetailleDtos(List.of(pd)).size());
    }

    @Test
    void projetDetaille_withoutProjet() {
        assertNull(DtoMapper.toDto(new ProjetDetaille()).projetId());
        assertNull(DtoMapper.toEntity(new ProjetDetailleDTO(1L, "d", "t", 1.0, null, null)).getProjet());
    }

    @Test
    void nullInputs_giveNull() {
        assertNull(DtoMapper.toDto((Entreprise) null));
        assertNull(DtoMapper.toDto((Equipe) null));
        assertNull(DtoMapper.toDto((Projet) null));
        assertNull(DtoMapper.toDto((ProjetDetaille) null));
        assertNull(DtoMapper.toEntity((EntrepriseDTO) null));
        assertNull(DtoMapper.toEntity((EquipeDTO) null));
        assertNull(DtoMapper.toEntity((ProjetDTO) null));
        assertNull(DtoMapper.toEntity((ProjetDetailleDTO) null));
    }
}