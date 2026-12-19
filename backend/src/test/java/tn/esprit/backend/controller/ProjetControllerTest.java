package tn.esprit.backend.controller;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import tn.esprit.backend.dto.ProjetDTO;
import tn.esprit.backend.service.IProjetService;
import java.util.List;
import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
class ProjetControllerTest {
    @Mock private IProjetService service;
    @InjectMocks private ProjetController controller;

    @Test void add() {
        ProjetDTO dto = new ProjetDTO(1L, "Application");
        when(service.addProjet(dto)).thenReturn(dto);
        assertEquals(dto, controller.addProjet(dto));
    }

    @Test void update() {
        ProjetDTO dto = new ProjetDTO(1L, "Application");
        when(service.updateProjet(dto)).thenReturn(dto);
        assertEquals(dto, controller.updateProjet(dto));
    }

    @Test void delete() {
        controller.deleteProjet(1L);
        verify(service).deleteProjet(1L);
    }

    @Test void getById() {
        ProjetDTO dto = new ProjetDTO(1L, "Application");
        when(service.getProjetById(1L)).thenReturn(dto);
        assertEquals(dto, controller.getProjetById(1L));
    }

    @Test void getAll() {
        when(service.getAllProjets()).thenReturn(List.of());
        assertTrue(controller.getAllProjets().isEmpty());
    }
}
