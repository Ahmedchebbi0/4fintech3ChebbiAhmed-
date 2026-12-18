package tn.esprit.backend.service;

import tn.esprit.backend.dto.EntrepriseDTO;

import java.util.List;

public interface IEntrepriseService {

    EntrepriseDTO addEntreprise(EntrepriseDTO entrepriseDTO);

    EntrepriseDTO updateEntreprise(EntrepriseDTO entrepriseDTO);

    void deleteEntreprise(Long id);

    EntrepriseDTO getEntrepriseById(Long id);

    List<EntrepriseDTO> getAllEntreprises();
}
