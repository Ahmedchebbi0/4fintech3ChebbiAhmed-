package tn.esprit.backend.controller;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import tn.esprit.backend.dto.ProjetDetailleDTO;
import tn.esprit.backend.service.IProjetDetailleService;

import java.util.List;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
class ProjetDetailleControllerTest {

    @Mock
    private IProjetDetailleService service;

    @InjectMocks
    private ProjetDetailleController controller;

    @Test
    void add() {
        ProjetDetailleDTO dto = new ProjetDetailleDTO(
                1L, "Gestion", "Spring Boot", 1500.0, null, null);
        when(service.addProjetDetaille(dto)).thenReturn(dto);
        assertEquals(dto, controller.addProjetDetaille(dto));
    }

    @Test
    void update() {
        ProjetDetailleDTO dto = new ProjetDetailleDTO(
                1L, "Gestion", "Spring Boot", 1500.0, null, null);
        when(service.updateProjetDetaille(dto)).thenReturn(dto);
        assertEquals(dto, controller.updateProjetDetaille(dto));
    }

    @Test
    void delete() {
        controller.deleteProjetDetaille(1L);
        verify(service).deleteProjetDetaille(1L);
    }

    @Test
    void getById() {
        ProjetDetailleDTO dto = new ProjetDetailleDTO(
                1L, "Gestion", "Spring Boot", 1500.0, null, null);
        when(service.getProjetDetailleById(1L)).thenReturn(dto);
        assertEquals(dto, controller.getProjetDetailleById(1L));
    }

    @Test
    void getAll() {
        when(service.getAllProjetsDetailles()).thenReturn(List.of());
        assertTrue(controller.getAllProjetsDetailles().isEmpty());
    }

    @Test
    void getByProjet() {
        when(service.getProjetDetaillesByProjet(1L)).thenReturn(List.of());
        assertTrue(controller.getProjetDetaillesByProjet(1L).isEmpty());
    }

    @Test
    void assignProjet() {
        ProjetDetailleDTO dto = new ProjetDetailleDTO(
                1L, "Gestion", "Spring Boot", 1500.0, null, null);
        when(service.assignProjetDetailleToProjet(1L, 2L)).thenReturn(dto);
        assertEquals(dto, controller.assignProjetDetailleToProjet(1L, 2L));
    }
}
