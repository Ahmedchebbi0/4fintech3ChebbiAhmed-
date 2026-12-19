package tn.esprit.backend.service.impl;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import tn.esprit.backend.dto.*;
import tn.esprit.backend.entity.*;
import tn.esprit.backend.repository.*;

import java.time.LocalDate;
import java.util.List;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
class ProjetDetailleServiceImplTest {

    @Mock
    private ProjetDetailleRepository detailRepository;

    @Mock
    private ProjetRepository projetRepository;

    @InjectMocks
    private ProjetDetailleServiceImpl detailService;

    private ProjetDetaille detail;
    private Projet projet;

    @BeforeEach
    void setUp() {
        projet = new Projet();
        projet.setId(1L);
        projet.setSujet("Application DevOps");

        detail = new ProjetDetaille();
        detail.setId(1L);
        detail.setDescription("Gestion des projets");
        detail.setTechnologie("Spring Boot");
        detail.setCoutProvisoire(1500.0);
        detail.setDateDebut(LocalDate.of(2026, 1, 10));
        detail.setProjet(projet);
    }

    @Test
    void testAddProjetDetaille() {
        ProjetDetailleDTO dto = new ProjetDetailleDTO(
                null, "Gestion des projets", "Spring Boot",
                1500.0, LocalDate.of(2026, 1, 10),
                new ProjetDTO(1L, "Application DevOps")
        );

        when(projetRepository.findById(1L)).thenReturn(Optional.of(projet));
        when(detailRepository.save(any(ProjetDetaille.class))).thenReturn(detail);

        ProjetDetailleDTO result = detailService.addProjetDetaille(dto);

        assertEquals("Gestion des projets", result.getDescription());
        assertEquals("Spring Boot", result.getTechnologie());
        assertNotNull(result.getProjet());
    }

    @Test
    void testUpdateProjetDetaille() {
        ProjetDetailleDTO dto = new ProjetDetailleDTO(
                1L, "Description modifiée", "Java",
                2000.0, LocalDate.of(2026, 2, 1),
                new ProjetDTO(1L, "Application DevOps")
        );

        when(detailRepository.findById(1L)).thenReturn(Optional.of(detail));
        when(projetRepository.findById(1L)).thenReturn(Optional.of(projet));
        when(detailRepository.save(any(ProjetDetaille.class))).thenReturn(detail);

        ProjetDetailleDTO result = detailService.updateProjetDetaille(dto);

        assertEquals("Description modifiée", result.getDescription());
        assertEquals("Java", result.getTechnologie());
    }

    @Test
    void testDeleteProjetDetaille() {
        detailService.deleteProjetDetaille(1L);
        verify(detailRepository).deleteById(1L);
    }

    @Test
    void testGetProjetDetailleById() {
        when(detailRepository.findById(1L)).thenReturn(Optional.of(detail));

        ProjetDetailleDTO result = detailService.getProjetDetailleById(1L);

        assertNotNull(result);
        assertEquals("Gestion des projets", result.getDescription());
    }

    @Test
    void testGetAllProjetsDetailles() {
        when(detailRepository.findAll()).thenReturn(List.of(detail));

        List<ProjetDetailleDTO> result = detailService.getAllProjetsDetailles();

        assertEquals(1, result.size());
    }

    @Test
    void testGetProjetDetaillesByProjet() {
        when(detailRepository.findByProjetId(1L)).thenReturn(List.of(detail));

        List<ProjetDetailleDTO> result = detailService.getProjetDetaillesByProjet(1L);

        assertEquals(1, result.size());
    }

    @Test
    void testAssignProjetDetailleToProjet() {
        when(detailRepository.findById(1L)).thenReturn(Optional.of(detail));
        when(projetRepository.findById(1L)).thenReturn(Optional.of(projet));
        when(detailRepository.save(any(ProjetDetaille.class))).thenReturn(detail);

        ProjetDetailleDTO result = detailService.assignProjetDetailleToProjet(1L, 1L);

        assertNotNull(result);
        verify(detailRepository).save(detail);
    }
}
