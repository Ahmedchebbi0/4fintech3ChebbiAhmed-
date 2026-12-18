package tn.esprit.backend.service.impl;

import lombok.AllArgsConstructor;
import org.springframework.stereotype.Service;
import tn.esprit.backend.dto.ProjetDTO;
import tn.esprit.backend.dto.ProjetDetailleDTO;
import tn.esprit.backend.entity.Projet;
import tn.esprit.backend.entity.ProjetDetaille;
import tn.esprit.backend.repository.ProjetDetailleRepository;
import tn.esprit.backend.repository.ProjetRepository;
import tn.esprit.backend.service.IProjetDetailleService;

import java.util.List;

@Service
@AllArgsConstructor
public class ProjetDetailleServiceImpl implements IProjetDetailleService {

    private final ProjetDetailleRepository projetDetailleRepository;
    private final ProjetRepository projetRepository;

    @Override
    public ProjetDetailleDTO addProjetDetaille(ProjetDetailleDTO dto) {
        ProjetDetaille detail = new ProjetDetaille();
        detail.setDescription(dto.getDescription());
        detail.setTechnologie(dto.getTechnologie());
        detail.setCoutProvisoire(dto.getCoutProvisoire());
        detail.setDateDebut(dto.getDateDebut());

        if (dto.getProjet() != null && dto.getProjet().getId() != null) {
            Projet projet = projetRepository.findById(dto.getProjet().getId())
                    .orElseThrow(() -> new RuntimeException("Projet introuvable"));
            detail.setProjet(projet);
        }

        return toDTO(projetDetailleRepository.save(detail));
    }

    @Override
    public ProjetDetailleDTO updateProjetDetaille(ProjetDetailleDTO dto) {
        ProjetDetaille detail = projetDetailleRepository.findById(dto.getId())
                .orElseThrow(() -> new RuntimeException("Projet détaillé introuvable"));

        detail.setDescription(dto.getDescription());
        detail.setTechnologie(dto.getTechnologie());
        detail.setCoutProvisoire(dto.getCoutProvisoire());
        detail.setDateDebut(dto.getDateDebut());

        if (dto.getProjet() != null && dto.getProjet().getId() != null) {
            Projet projet = projetRepository.findById(dto.getProjet().getId())
                    .orElseThrow(() -> new RuntimeException("Projet introuvable"));
            detail.setProjet(projet);
        } else {
            detail.setProjet(null);
        }

        return toDTO(projetDetailleRepository.save(detail));
    }

    @Override
    public void deleteProjetDetaille(Long id) {
        projetDetailleRepository.deleteById(id);
    }

    @Override
    public ProjetDetailleDTO getProjetDetailleById(Long id) {
        return projetDetailleRepository.findById(id)
                .map(this::toDTO)
                .orElse(null);
    }

    @Override
    public List<ProjetDetailleDTO> getAllProjetsDetailles() {
        return projetDetailleRepository.findAll()
                .stream()
                .map(this::toDTO)
                .toList();
    }

    @Override
    public List<ProjetDetailleDTO> getProjetDetaillesByProjet(Long projetId) {
        return projetDetailleRepository.findByProjetId(projetId)
                .stream()
                .map(this::toDTO)
                .toList();
    }

    @Override
    public ProjetDetailleDTO assignProjetDetailleToProjet(Long detailId, Long projetId) {
        ProjetDetaille detail = projetDetailleRepository.findById(detailId)
                .orElseThrow(() -> new RuntimeException("Projet détaillé introuvable"));

        Projet projet = projetRepository.findById(projetId)
                .orElseThrow(() -> new RuntimeException("Projet introuvable"));

        detail.setProjet(projet);
        return toDTO(projetDetailleRepository.save(detail));
    }

    private ProjetDetailleDTO toDTO(ProjetDetaille detail) {
        ProjetDTO projetDTO = null;

        if (detail.getProjet() != null) {
            projetDTO = new ProjetDTO(
                    detail.getProjet().getId(),
                    detail.getProjet().getSujet()
            );
        }

        return new ProjetDetailleDTO(
                detail.getId(),
                detail.getDescription(),
                detail.getTechnologie(),
                detail.getCoutProvisoire(),
                detail.getDateDebut(),
                projetDTO
        );
    }
}
