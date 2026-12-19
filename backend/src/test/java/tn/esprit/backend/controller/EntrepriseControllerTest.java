package tn.esprit.backend.controller;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import tn.esprit.backend.dto.EntrepriseDTO;
import tn.esprit.backend.service.IEntrepriseService;

import java.util.List;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
class EntrepriseControllerTest {

    @Mock
    private IEntrepriseService service;

    @InjectMocks
    private EntrepriseController controller;

    @Test
    void add() {
        EntrepriseDTO dto = new EntrepriseDTO(1L, "ESPRIT", "Tunis");
        when(service.addEntreprise(dto)).thenReturn(dto);
        assertEquals(dto, controller.addEntreprise(dto));
    }

    @Test
    void update() {
        EntrepriseDTO dto = new EntrepriseDTO(1L, "ESPRIT", "Tunis");
        when(service.updateEntreprise(dto)).thenReturn(dto);
        assertEquals(dto, controller.updateEntreprise(dto));
    }

    @Test
    void delete() {
        controller.deleteEntreprise(1L);
        verify(service).deleteEntreprise(1L);
    }

    @Test
    void getById() {
        EntrepriseDTO dto = new EntrepriseDTO(1L, "ESPRIT", "Tunis");
        when(service.getEntrepriseById(1L)).thenReturn(dto);
        assertEquals(dto, controller.getEntrepriseById(1L));
    }

    @Test
    void getAll() {
        when(service.getAllEntreprises()).thenReturn(List.of());
        assertTrue(controller.getAllEntreprises().isEmpty());
    }
}
