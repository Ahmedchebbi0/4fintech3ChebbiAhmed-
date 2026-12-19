package tn.esprit.backend.controller;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import tn.esprit.backend.dto.EquipeDTO;
import tn.esprit.backend.service.IEquipeService;

import java.util.List;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
class EquipeControllerTest {

    @Mock
    private IEquipeService service;

    @InjectMocks
    private EquipeController controller;

    @Test
    void add() {
        EquipeDTO dto = new EquipeDTO(1L, "Equipe Dev", "Java", null);
        when(service.addEquipe(dto)).thenReturn(dto);
        assertEquals(dto, controller.addEquipe(dto));
    }

    @Test
    void update() {
        EquipeDTO dto = new EquipeDTO(1L, "Equipe Dev", "Java", null);
        when(service.updateEquipe(dto)).thenReturn(dto);
        assertEquals(dto, controller.updateEquipe(dto));
    }

    @Test
    void delete() {
        controller.deleteEquipe(1L);
        verify(service).deleteEquipe(1L);
    }

    @Test
    void getById() {
        EquipeDTO dto = new EquipeDTO(1L, "Equipe Dev", "Java", null);
        when(service.getEquipeById(1L)).thenReturn(dto);
        assertEquals(dto, controller.getEquipeById(1L));
    }

    @Test
    void getAll() {
        when(service.getAllEquipes()).thenReturn(List.of());
        assertTrue(controller.getAllEquipes().isEmpty());
    }

    @Test
    void getByEntreprise() {
        when(service.getEquipesByEntreprise(1L)).thenReturn(List.of());
        assertTrue(controller.getEquipesByEntreprise(1L).isEmpty());
    }

    @Test
    void assignEntreprise() {
        EquipeDTO dto = new EquipeDTO(1L, "Equipe Dev", "Java", null);
        when(service.assignEquipeToEntreprise(1L, 2L)).thenReturn(dto);
        assertEquals(dto, controller.assignEquipeToEntreprise(1L, 2L));
    }

    @Test
    void assignProjet() {
        EquipeDTO dto = new EquipeDTO(1L, "Equipe Dev", "Java", null);
        when(service.assignEquipeToProjet(1L, 3L)).thenReturn(dto);
        assertEquals(dto, controller.assignEquipeToProjet(1L, 3L));
    }
}
