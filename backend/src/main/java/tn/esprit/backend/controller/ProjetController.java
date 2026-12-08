package tn.esprit.backend.controller;

import lombok.AllArgsConstructor;
import org.springframework.web.bind.annotation.*;
import tn.esprit.backend.dto.ProjetDTO;
import tn.esprit.backend.mapper.DtoMapper;
import tn.esprit.backend.service.IProjetService;

import java.util.List;

@RestController
@RequestMapping("/projet")
@AllArgsConstructor
public class ProjetController {

    private final IProjetService projetService;

    @PostMapping("/add")
    public ProjetDTO addProjet(@RequestBody ProjetDTO projet) {
        return DtoMapper.toDto(projetService.addProjet(DtoMapper.toEntity(projet)));
    }

    @PutMapping("/update")
    public ProjetDTO updateProjet(@RequestBody ProjetDTO projet) {
        return DtoMapper.toDto(projetService.updateProjet(DtoMapper.toEntity(projet)));
    }

    @DeleteMapping("/delete/{id}")
    public void deleteProjet(@PathVariable Long id) {
        projetService.deleteProjet(id);
    }

    @GetMapping("/get/{id}")
    public ProjetDTO getProjetById(@PathVariable Long id) {
        return DtoMapper.toDto(projetService.getProjetById(id));
    }

    @GetMapping("/all")
    public List<ProjetDTO> getAllProjets() {
        return DtoMapper.toProjetDtos(projetService.getAllProjets());
    }
}