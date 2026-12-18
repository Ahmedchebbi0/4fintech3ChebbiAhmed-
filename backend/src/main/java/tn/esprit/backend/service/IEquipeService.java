package tn.esprit.backend.service;

import tn.esprit.backend.dto.EquipeDTO;

import java.util.List;

public interface IEquipeService {

    EquipeDTO addEquipe(EquipeDTO equipeDTO);

    EquipeDTO updateEquipe(EquipeDTO equipeDTO);

    void deleteEquipe(Long id);

    EquipeDTO getEquipeById(Long id);

    List<EquipeDTO> getAllEquipes();

    List<EquipeDTO> getEquipesByEntreprise(Long entrepriseId);

    EquipeDTO assignEquipeToEntreprise(Long equipeId, Long entrepriseId);

    EquipeDTO assignEquipeToProjet(Long equipeId, Long projetId);
}
