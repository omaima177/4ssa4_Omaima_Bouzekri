package tn.esprit.backend.controller;

import lombok.AllArgsConstructor;
import org.springframework.web.bind.annotation.*;
import tn.esprit.backend.dto.ProjetDetailleDTO;
import tn.esprit.backend.mapper.DtoMapper;
import tn.esprit.backend.service.IProjetDetailleService;

import java.util.List;

@RestController
@RequestMapping("/projet-detaille")
@AllArgsConstructor
public class ProjetDetailleController {

    private final IProjetDetailleService projetDetailleService;

    @PostMapping("/add")
    public ProjetDetailleDTO addProjetDetaille(@RequestBody ProjetDetailleDTO projetDetaille) {
        return DtoMapper.toDto(projetDetailleService.addProjetDetaille(DtoMapper.toEntity(projetDetaille)));
    }

    @PutMapping("/update")
    public ProjetDetailleDTO updateProjetDetaille(@RequestBody ProjetDetailleDTO projetDetaille) {
        return DtoMapper.toDto(projetDetailleService.updateProjetDetaille(DtoMapper.toEntity(projetDetaille)));
    }

    @DeleteMapping("/delete/{id}")
    public void deleteProjetDetaille(@PathVariable Long id) {
        projetDetailleService.deleteProjetDetaille(id);
    }

    @GetMapping("/get/{id}")
    public ProjetDetailleDTO getProjetDetailleById(@PathVariable Long id) {
        return DtoMapper.toDto(projetDetailleService.getProjetDetailleById(id));
    }

    @GetMapping("/all")
    public List<ProjetDetailleDTO> getAllProjetsDetailles() {
        return DtoMapper.toProjetDetailleDtos(projetDetailleService.getAllProjetsDetailles());
    }

    @GetMapping("/by-projet/{projetId}")
    public List<ProjetDetailleDTO> getProjetDetaillesByProjet(@PathVariable Long projetId) {
        return DtoMapper.toProjetDetailleDtos(projetDetailleService.getProjetDetaillesByProjet(projetId));
    }

    @PutMapping("/assign-projet/{projetDetailleId}/{projetId}")
    public ProjetDetailleDTO assignProjetDetailleToProjet(@PathVariable Long projetDetailleId,
                                                          @PathVariable Long projetId) {
        return DtoMapper.toDto(projetDetailleService.assignProjetDetailleToProjet(projetDetailleId, projetId));
    }
}