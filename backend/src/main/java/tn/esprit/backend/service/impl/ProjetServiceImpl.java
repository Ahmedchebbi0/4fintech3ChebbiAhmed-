package tn.esprit.backend.service.impl;

import lombok.AllArgsConstructor;
import org.springframework.stereotype.Service;
import tn.esprit.backend.dto.ProjetDTO;
import tn.esprit.backend.entity.Projet;
import tn.esprit.backend.repository.ProjetRepository;
import tn.esprit.backend.service.IProjetService;

import java.util.List;

@Service
@AllArgsConstructor
public class ProjetServiceImpl implements IProjetService {

    private final ProjetRepository projetRepository;

    @Override
    public ProjetDTO addProjet(ProjetDTO projetDTO) {
        Projet projet = new Projet();
        projet.setSujet(projetDTO.getSujet());
        return toDTO(projetRepository.save(projet));
    }

    @Override
    public ProjetDTO updateProjet(ProjetDTO projetDTO) {
        Projet projet = projetRepository.findById(projetDTO.getId())
                .orElseThrow(() -> new RuntimeException("Projet introuvable"));

        projet.setSujet(projetDTO.getSujet());
        return toDTO(projetRepository.save(projet));
    }

    @Override
    public void deleteProjet(Long id) {
        projetRepository.deleteById(id);
    }

    @Override
    public ProjetDTO getProjetById(Long id) {
        return projetRepository.findById(id)
                .map(this::toDTO)
                .orElse(null);
    }

    @Override
    public List<ProjetDTO> getAllProjets() {
        return projetRepository.findAll()
                .stream()
                .map(this::toDTO)
                .toList();
    }

    private ProjetDTO toDTO(Projet projet) {
        return new ProjetDTO(projet.getId(), projet.getSujet());
    }
}
