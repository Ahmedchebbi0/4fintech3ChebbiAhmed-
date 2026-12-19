package tn.esprit.backend.service.impl;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import tn.esprit.backend.dto.ProjetDTO;
import tn.esprit.backend.entity.Projet;
import tn.esprit.backend.repository.ProjetRepository;

import java.util.List;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
class ProjetServiceImplTest {

    @Mock
    private ProjetRepository projetRepository;

    @InjectMocks
    private ProjetServiceImpl projetService;

    private Projet projet;

    @BeforeEach
    void setUp() {
        projet = new Projet();
        projet.setId(1L);
        projet.setSujet("Application de gestion");
    }

    @Test
    void testAddProjet() {
        ProjetDTO dto = new ProjetDTO(null, "Application de gestion");
        when(projetRepository.save(any(Projet.class))).thenReturn(projet);

        ProjetDTO result = projetService.addProjet(dto);

        assertEquals("Application de gestion", result.getSujet());
        verify(projetRepository).save(any(Projet.class));
    }

    @Test
    void testUpdateProjet() {
        ProjetDTO dto = new ProjetDTO(1L, "Application mise à jour");
        when(projetRepository.findById(1L)).thenReturn(Optional.of(projet));
        when(projetRepository.save(any(Projet.class))).thenReturn(projet);

        ProjetDTO result = projetService.updateProjet(dto);

        assertEquals("Application mise à jour", result.getSujet());
        verify(projetRepository).save(projet);
    }

    @Test
    void testDeleteProjet() {
        projetService.deleteProjet(1L);

        verify(projetRepository).deleteById(1L);
    }

    @Test
    void testGetProjetById() {
        when(projetRepository.findById(1L)).thenReturn(Optional.of(projet));

        ProjetDTO result = projetService.getProjetById(1L);

        assertNotNull(result);
        assertEquals("Application de gestion", result.getSujet());
    }

    @Test
    void testGetAllProjets() {
        when(projetRepository.findAll()).thenReturn(List.of(projet));

        List<ProjetDTO> result = projetService.getAllProjets();

        assertEquals(1, result.size());
        assertEquals("Application de gestion", result.get(0).getSujet());
    }
}

