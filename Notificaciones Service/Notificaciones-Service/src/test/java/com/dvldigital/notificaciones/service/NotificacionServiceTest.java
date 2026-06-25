package com.dvldigital.notificaciones.service;

import com.dvldigital.notificaciones.model.Notificacion;
import com.dvldigital.notificaciones.repository.NotificacionRepository;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.time.LocalDate;
import java.util.List;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
class NotificacionServiceTest {

    @Mock
    private NotificacionRepository notificacionRepository;

    @InjectMocks
    private NotificacionService notificacionService;

    private Notificacion notificacionEjemplo() {
        Notificacion n = new Notificacion();
        n.setId("noti-1");
        n.setDestinario("cliente@dvldigital.com");
        n.setAsunto("Tu orden ha sido creada");
        n.setCuerpo("Tu orden #o-1 ha sido registrada");
        n.setTipoEvento("orden_creada");
        n.setEstado("pendiente");
        n.setFechaCreacion(LocalDate.now());
        return n;
    }

    @Test
    void obtenerTodos_retornaListaDeNotificaciones() {
        when(notificacionRepository.findAll()).thenReturn(List.of(notificacionEjemplo()));

        List<Notificacion> resultado = notificacionService.obtenerTodos();

        assertEquals(1, resultado.size());
        verify(notificacionRepository).findAll();
    }

    @Test
    void obtenerPorId_conIdExistente_retornaNotificacion() {
        Notificacion notificacion = notificacionEjemplo();
        when(notificacionRepository.findById("noti-1")).thenReturn(Optional.of(notificacion));

        Optional<Notificacion> resultado = notificacionService.obtenerPorId("noti-1");

        assertTrue(resultado.isPresent());
        assertEquals("noti-1", resultado.get().getId());
    }

    @Test
    void crear_guardaYRetornaNotificacion() {
        Notificacion notificacion = notificacionEjemplo();
        when(notificacionRepository.save(notificacion)).thenReturn(notificacion);

        Notificacion resultado = notificacionService.crear(notificacion);

        assertNotNull(resultado);
        assertEquals("orden_creada", resultado.getTipoEvento());
        verify(notificacionRepository).save(notificacion);
    }

    @Test
    void obtenerPorTipoEvento_retornaNotificacionesFiltradas() {
        when(notificacionRepository.findByTipoEvento("orden_creada"))
                .thenReturn(List.of(notificacionEjemplo()));

        List<Notificacion> resultado = notificacionService.obtenerPorTipoEvento("orden_creada");

        assertEquals(1, resultado.size());
        assertEquals("orden_creada", resultado.get(0).getTipoEvento());
    }

    @Test
    void obtenerPorEstado_retornaNotificacionesPendientes() {
        when(notificacionRepository.findByEstado("pendiente"))
                .thenReturn(List.of(notificacionEjemplo()));

        List<Notificacion> resultado = notificacionService.obtenerPorEstado("pendiente");

        assertEquals(1, resultado.size());
        assertEquals("pendiente", resultado.get(0).getEstado());
    }
}
