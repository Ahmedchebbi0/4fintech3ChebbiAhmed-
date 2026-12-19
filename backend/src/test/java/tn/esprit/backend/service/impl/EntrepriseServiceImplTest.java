package tn.esprit.backend.service.impl;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import tn.esprit.backend.dto.EntrepriseDTO;
import tn.esprit.backend.entity.Entreprise;
import tn.esprit.backend.repository.EntrepriseRepository;

import java.util.List;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
class EntrepriseServiceImplTest {

    @Mock
    private EntrepriseRepository entrepriseRepository;

    @InjectMocks
    private EntrepriseServiceImpl entrepriseService;

    private Entreprise entreprise;

    @BeforeEach
    void setUp() {
        entreprise = new Entreprise();
        entreprise.setId(1L);
        entreprise.setNom("ESPRIT");
        entreprise.setAdresse("Tunis");
    }

    @Test
    void testAddEntreprise() {
        EntrepriseDTO dto = new EntrepriseDTO(null, "ESPRIT", "Tunis");
        when(entrepriseRepository.save(any(Entreprise.class))).thenReturn(entreprise);

        EntrepriseDTO result = entrepriseService.addEntreprise(dto);

        assertEquals("ESPRIT", result.getNom());
        assertEquals("Tunis", result.getAdresse());
        verify(entrepriseRepository).save(any(Entreprise.class));
    }

    @Test
    void testUpdateEntreprise() {
        EntrepriseDTO dto = new EntrepriseDTO(1L, "ESPRIT Updated", "Ariana");
        when(entrepriseRepository.findById(1L)).thenReturn(Optional.of(entreprise));
        when(entrepriseRepository.save(any(Entreprise.class))).thenReturn(entreprise);

        EntrepriseDTO result = entrepriseService.updateEntreprise(dto);

        assertEquals("ESPRIT Updated", result.getNom());
        assertEquals("Ariana", result.getAdresse());
        verify(entrepriseRepository).save(entreprise);
    }

    @Test
    void testDeleteEntreprise() {
        entrepriseService.deleteEntreprise(1L);

        verify(entrepriseRepository).deleteById(1L);
    }

    @Test
    void testGetEntrepriseById() {
        when(entrepriseRepository.findById(1L)).thenReturn(Optional.of(entreprise));

        EntrepriseDTO result = entrepriseService.getEntrepriseById(1L);

        assertNotNull(result);
        assertEquals("ESPRIT", result.getNom());
    }

    @Test
    void testGetAllEntreprises() {
        when(entrepriseRepository.findAll()).thenReturn(List.of(entreprise));

        List<EntrepriseDTO> result = entrepriseService.getAllEntreprises();

        assertEquals(1, result.size());
        assertEquals("ESPRIT", result.get(0).getNom());
    }
}
