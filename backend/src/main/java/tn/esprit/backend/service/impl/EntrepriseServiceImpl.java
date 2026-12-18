package tn.esprit.backend.service.impl;

import lombok.AllArgsConstructor;
import org.springframework.stereotype.Service;
import tn.esprit.backend.dto.EntrepriseDTO;
import tn.esprit.backend.entity.Entreprise;
import tn.esprit.backend.repository.EntrepriseRepository;
import tn.esprit.backend.service.IEntrepriseService;

import java.util.List;

@Service
@AllArgsConstructor
public class EntrepriseServiceImpl implements IEntrepriseService {

    private final EntrepriseRepository entrepriseRepository;

    @Override
    public EntrepriseDTO addEntreprise(EntrepriseDTO entrepriseDTO) {
        Entreprise entreprise = new Entreprise();
        entreprise.setNom(entrepriseDTO.getNom());
        entreprise.setAdresse(entrepriseDTO.getAdresse());

        return toDTO(entrepriseRepository.save(entreprise));
    }

    @Override
    public EntrepriseDTO updateEntreprise(EntrepriseDTO entrepriseDTO) {
        Entreprise entreprise = entrepriseRepository.findById(entrepriseDTO.getId())
                .orElseThrow(() -> new RuntimeException("Entreprise introuvable"));

        entreprise.setNom(entrepriseDTO.getNom());
        entreprise.setAdresse(entrepriseDTO.getAdresse());

        return toDTO(entrepriseRepository.save(entreprise));
    }

    @Override
    public void deleteEntreprise(Long id) {
        entrepriseRepository.deleteById(id);
    }

    @Override
    public EntrepriseDTO getEntrepriseById(Long id) {
        return entrepriseRepository.findById(id)
                .map(this::toDTO)
                .orElse(null);
    }

    @Override
    public List<EntrepriseDTO> getAllEntreprises() {
        return entrepriseRepository.findAll()
                .stream()
                .map(this::toDTO)
                .toList();
    }

    private EntrepriseDTO toDTO(Entreprise entreprise) {
        return new EntrepriseDTO(
                entreprise.getId(),
                entreprise.getNom(),
                entreprise.getAdresse()
        );
    }
}
