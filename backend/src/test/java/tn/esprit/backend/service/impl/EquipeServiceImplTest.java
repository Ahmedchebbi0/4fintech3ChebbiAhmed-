package tn.esprit.backend.service.impl;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import tn.esprit.backend.dto.EquipeDTO;
import tn.esprit.backend.dto.EntrepriseDTO;
import tn.esprit.backend.entity.Equipe;
import tn.esprit.backend.entity.Entreprise;
import tn.esprit.backend.entity.Projet;
import tn.esprit.backend.repository.EquipeRepository;
import tn.esprit.backend.repository.EntrepriseRepository;
import tn.esprit.backend.repository.ProjetRepository;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
class EquipeServiceImplTest {

    @Mock
    private EquipeRepository equipeRepository;

    @Mock
    private EntrepriseRepository entrepriseRepository;

    @Mock
    private ProjetRepository projetRepository;

    @InjectMocks
    private EquipeServiceImpl equipeService;

    private Equipe equipe;
    private Entreprise entreprise;

    @BeforeEach
    void setUp() {
        entreprise = new Entreprise();
        entreprise.setId(1L);
        entreprise.setNom("ESPRIT");
        entreprise.setAdresse("Tunis");

        equipe = new Equipe();
        equipe.setId(1L);
        equipe.setNom("Equipe Dev");
        equipe.setSpecialite("Développement");
        equipe.setEntreprise(entreprise);
        equipe.setProjets(new ArrayList<>());
    }

    @Test
    void testAddEquipe() {
        EquipeDTO dto = new EquipeDTO(
                null, "Equipe Dev", "Développement",
                new EntrepriseDTO(1L, "ESPRIT", "Tunis")
        );

        when(entrepriseRepository.findById(1L))
                .thenReturn(Optional.of(entreprise));
        when(equipeRepository.save(any(Equipe.class))).thenReturn(equipe);

        EquipeDTO result = equipeService.addEquipe(dto);

        assertEquals("Equipe Dev", result.getNom());
        assertEquals("ESPRIT", result.getEntreprise().getNom());
        verify(equipeRepository).save(any(Equipe.class));
    }

    @Test
    void testUpdateEquipe() {
        EquipeDTO dto = new EquipeDTO(
                1L, "Equipe Updated", "Java",
                new EntrepriseDTO(1L, "ESPRIT", "Tunis")
        );

        when(equipeRepository.findById(1L)).thenReturn(Optional.of(equipe));
        when(entrepriseRepository.findById(1L))
                .thenReturn(Optional.of(entreprise));
        when(equipeRepository.save(any(Equipe.class))).thenReturn(equipe);

        EquipeDTO result = equipeService.updateEquipe(dto);

        assertEquals("Equipe Updated", result.getNom());
        assertEquals("Java", result.getSpecialite());
    }

    @Test
    void testDeleteEquipe() {
        equipeService.deleteEquipe(1L);
        verify(equipeRepository).deleteById(1L);
    }

    @Test
    void testGetEquipeById() {
        when(equipeRepository.findById(1L)).thenReturn(Optional.of(equipe));

        EquipeDTO result = equipeService.getEquipeById(1L);

        assertNotNull(result);
        assertEquals("Equipe Dev", result.getNom());
    }

    @Test
    void testGetAllEquipes() {
        when(equipeRepository.findAll()).thenReturn(List.of(equipe));

        List<EquipeDTO> result = equipeService.getAllEquipes();

        assertEquals(1, result.size());
        assertEquals("Equipe Dev", result.get(0).getNom());
    }

    @Test
    void testGetEquipesByEntreprise() {
        when(equipeRepository.findByEntrepriseId(1L))
                .thenReturn(List.of(equipe));

        List<EquipeDTO> result = equipeService.getEquipesByEntreprise(1L);

        assertEquals(1, result.size());
        assertEquals("ESPRIT", result.get(0).getEntreprise().getNom());
    }

    @Test
    void testAssignEquipeToEntreprise() {
        when(equipeRepository.findById(1L)).thenReturn(Optional.of(equipe));
        when(entrepriseRepository.findById(1L))
                .thenReturn(Optional.of(entreprise));
        when(equipeRepository.save(any(Equipe.class))).thenReturn(equipe);

        EquipeDTO result = equipeService.assignEquipeToEntreprise(1L, 1L);

        assertEquals("ESPRIT", result.getEntreprise().getNom());
    }

    @Test
    void testAssignEquipeToProjet() {
        Projet projet = new Projet();
        projet.setId(1L);

        when(equipeRepository.findById(1L)).thenReturn(Optional.of(equipe));
        when(projetRepository.findById(1L)).thenReturn(Optional.of(projet));
        when(equipeRepository.save(any(Equipe.class))).thenReturn(equipe);

        EquipeDTO result = equipeService.assignEquipeToProjet(1L, 1L);

        assertNotNull(result);
        verify(equipeRepository).save(equipe);
    }
}
