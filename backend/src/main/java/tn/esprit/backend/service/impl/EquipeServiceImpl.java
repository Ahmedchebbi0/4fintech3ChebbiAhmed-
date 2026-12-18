package tn.esprit.backend.service.impl;

import lombok.AllArgsConstructor;
import org.springframework.stereotype.Service;
import tn.esprit.backend.dto.EquipeDTO;
import tn.esprit.backend.dto.EntrepriseDTO;
import tn.esprit.backend.entity.Entreprise;
import tn.esprit.backend.entity.Equipe;
import tn.esprit.backend.entity.Projet;
import tn.esprit.backend.repository.EntrepriseRepository;
import tn.esprit.backend.repository.EquipeRepository;
import tn.esprit.backend.repository.ProjetRepository;
import tn.esprit.backend.service.IEquipeService;

import java.util.List;

@Service
@AllArgsConstructor
public class EquipeServiceImpl implements IEquipeService {

    private final EquipeRepository equipeRepository;
    private final EntrepriseRepository entrepriseRepository;
    private final ProjetRepository projetRepository;

    @Override
    public EquipeDTO addEquipe(EquipeDTO equipeDTO) {
        Equipe equipe = new Equipe();
        equipe.setNom(equipeDTO.getNom());
        equipe.setSpecialite(equipeDTO.getSpecialite());

        if (equipeDTO.getEntreprise() != null
                && equipeDTO.getEntreprise().getId() != null) {
            Entreprise entreprise = entrepriseRepository
                    .findById(equipeDTO.getEntreprise().getId())
                    .orElseThrow(() -> new RuntimeException("Entreprise introuvable"));
            equipe.setEntreprise(entreprise);
        }

        return toDTO(equipeRepository.save(equipe));
    }

    @Override
    public EquipeDTO updateEquipe(EquipeDTO equipeDTO) {
        Equipe equipe = equipeRepository.findById(equipeDTO.getId())
                .orElseThrow(() -> new RuntimeException("Equipe introuvable"));

        equipe.setNom(equipeDTO.getNom());
        equipe.setSpecialite(equipeDTO.getSpecialite());

        if (equipeDTO.getEntreprise() != null
                && equipeDTO.getEntreprise().getId() != null) {
            Entreprise entreprise = entrepriseRepository
                    .findById(equipeDTO.getEntreprise().getId())
                    .orElseThrow(() -> new RuntimeException("Entreprise introuvable"));
            equipe.setEntreprise(entreprise);
        } else {
            equipe.setEntreprise(null);
        }

        return toDTO(equipeRepository.save(equipe));
    }

    @Override
    public void deleteEquipe(Long id) {
        equipeRepository.deleteById(id);
    }

    @Override
    public EquipeDTO getEquipeById(Long id) {
        return equipeRepository.findById(id)
                .map(this::toDTO)
                .orElse(null);
    }

    @Override
    public List<EquipeDTO> getAllEquipes() {
        return equipeRepository.findAll()
                .stream()
                .map(this::toDTO)
                .toList();
    }

    @Override
    public List<EquipeDTO> getEquipesByEntreprise(Long entrepriseId) {
        return equipeRepository.findByEntrepriseId(entrepriseId)
                .stream()
                .map(this::toDTO)
                .toList();
    }

    @Override
    public EquipeDTO assignEquipeToEntreprise(Long equipeId, Long entrepriseId) {
        Equipe equipe = equipeRepository.findById(equipeId)
                .orElseThrow(() -> new RuntimeException("Equipe introuvable"));

        Entreprise entreprise = entrepriseRepository.findById(entrepriseId)
                .orElseThrow(() -> new RuntimeException("Entreprise introuvable"));

        equipe.setEntreprise(entreprise);
        return toDTO(equipeRepository.save(equipe));
    }

    @Override
    public EquipeDTO assignEquipeToProjet(Long equipeId, Long projetId) {
        Equipe equipe = equipeRepository.findById(equipeId)
                .orElseThrow(() -> new RuntimeException("Equipe introuvable"));

        Projet projet = projetRepository.findById(projetId)
                .orElseThrow(() -> new RuntimeException("Projet introuvable"));

        equipe.getProjets().add(projet);
        return toDTO(equipeRepository.save(equipe));
    }

    private EquipeDTO toDTO(Equipe equipe) {
        EntrepriseDTO entrepriseDTO = null;

        if (equipe.getEntreprise() != null) {
            entrepriseDTO = new EntrepriseDTO(
                    equipe.getEntreprise().getId(),
                    equipe.getEntreprise().getNom(),
                    equipe.getEntreprise().getAdresse()
            );
        }

        return new EquipeDTO(
                equipe.getId(),
                equipe.getNom(),
                equipe.getSpecialite(),
                entrepriseDTO
        );
    }
}
