package tn.esprit.backend.mapper;

import tn.esprit.backend.dto.EntrepriseDTO;
import tn.esprit.backend.dto.EquipeDTO;
import tn.esprit.backend.dto.ProjetDTO;
import tn.esprit.backend.dto.ProjetDetailleDTO;
import tn.esprit.backend.entity.Entreprise;
import tn.esprit.backend.entity.Equipe;
import tn.esprit.backend.entity.Projet;
import tn.esprit.backend.entity.ProjetDetaille;

import java.util.List;

/** Conversions entité <-> DTO : les entités JPA ne sortent jamais des services. */
public final class DtoMapper {

    private DtoMapper() {
    }

    // ---------- Entreprise
    public static EntrepriseDTO toDto(Entreprise e) {
        return e == null ? null : new EntrepriseDTO(e.getId(), e.getNom(), e.getAdresse());
    }

    public static Entreprise toEntity(EntrepriseDTO dto) {
        if (dto == null) {
            return null;
        }
        Entreprise e = new Entreprise();
        e.setId(dto.id());
        e.setNom(dto.nom());
        e.setAdresse(dto.adresse());
        return e;
    }

    public static List<EntrepriseDTO> toEntrepriseDtos(List<Entreprise> list) {
        return list.stream().map(DtoMapper::toDto).toList();
    }

    // ---------- Equipe
    public static EquipeDTO toDto(Equipe e) {
        return e == null ? null
                : new EquipeDTO(e.getId(), e.getNom(), e.getSpecialite(), toDto(e.getEntreprise()));
    }

    public static Equipe toEntity(EquipeDTO dto) {
        if (dto == null) {
            return null;
        }
        Equipe e = new Equipe();
        e.setId(dto.id());
        e.setNom(dto.nom());
        e.setSpecialite(dto.specialite());
        if (dto.entreprise() != null && dto.entreprise().id() != null) {
            // simple référence par id : les autres champs du client sont ignorés
            Entreprise ref = new Entreprise();
            ref.setId(dto.entreprise().id());
            e.setEntreprise(ref);
        }
        return e;
    }

    public static List<EquipeDTO> toEquipeDtos(List<Equipe> list) {
        return list.stream().map(DtoMapper::toDto).toList();
    }

    // ---------- Projet
    public static ProjetDTO toDto(Projet p) {
        return p == null ? null : new ProjetDTO(p.getId(), p.getSujet());
    }

    public static Projet toEntity(ProjetDTO dto) {
        if (dto == null) {
            return null;
        }
        Projet p = new Projet();
        p.setId(dto.id());
        p.setSujet(dto.sujet());
        return p;
    }

    public static List<ProjetDTO> toProjetDtos(List<Projet> list) {
        return list.stream().map(DtoMapper::toDto).toList();
    }

    // ---------- ProjetDetaille
    public static ProjetDetailleDTO toDto(ProjetDetaille p) {
        return p == null ? null
                : new ProjetDetailleDTO(p.getId(), p.getDescription(), p.getTechnologie(),
                p.getCoutProvisoire(), p.getDateDebut(),
                p.getProjet() == null ? null : p.getProjet().getId());
    }

    public static ProjetDetaille toEntity(ProjetDetailleDTO dto) {
        if (dto == null) {
            return null;
        }
        ProjetDetaille p = new ProjetDetaille();
        p.setId(dto.id());
        p.setDescription(dto.description());
        p.setTechnologie(dto.technologie());
        p.setCoutProvisoire(dto.coutProvisoire());
        p.setDateDebut(dto.dateDebut());
        if (dto.projetId() != null) {
            Projet ref = new Projet();
            ref.setId(dto.projetId());
            p.setProjet(ref);
        }
        return p;
    }

    public static List<ProjetDetailleDTO> toProjetDetailleDtos(List<ProjetDetaille> list) {
        return list.stream().map(DtoMapper::toDto).toList();
    }
}