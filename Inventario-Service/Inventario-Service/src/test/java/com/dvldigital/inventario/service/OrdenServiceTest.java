package com.dvldigital.inventario.service;

import com.dvldigital.inventario.model.entity.Orden;
import com.dvldigital.inventario.model.entity.Usuario;
import com.dvldigital.inventario.repository.OrdenRepository;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import org.springframework.test.util.ReflectionTestUtils;
import org.springframework.web.client.RestTemplate;

import java.time.LocalDate;
import java.util.List;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.ArgumentMatchers.*;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
class OrdenServiceTest {

    @Mock
    private OrdenRepository ordenRepository;

    @Mock
    private RestTemplate restTemplate;

    @InjectMocks
    private OrdenService ordenService;

    private Usuario usuarioEjemplo() {
        return new Usuario("u-1", "Ana García", "ana@dvldigital.com", "hash", "c", "1", LocalDate.now());
    }

    private Orden ordenEjemplo() {
        Orden orden = new Orden();
        orden.setId("o-1");
        orden.setUsuarioCliente(usuarioEjemplo());
        orden.setTotal(199.99);
        orden.setEstado("pendiente");
        orden.setFechaCreacion(LocalDate.now());
        return orden;
    }

    @Test
    void obtenerTodos_retornaListaDeOrdenes() {
        when(ordenRepository.findAll()).thenReturn(List.of(ordenEjemplo()));

        List<Orden> resultado = ordenService.obtenerTodos();

        assertEquals(1, resultado.size());
        verify(ordenRepository).findAll();
    }

    @Test
    void obtenerPorId_conIdExistente_retornaOrden() {
        Orden orden = ordenEjemplo();
        when(ordenRepository.findById("o-1")).thenReturn(Optional.of(orden));

        Optional<Orden> resultado = ordenService.obtenerPorId("o-1");

        assertTrue(resultado.isPresent());
        assertEquals("o-1", resultado.get().getId());
    }

    @Test
    void obtenerPorId_conIdInexistente_retornaVacio() {
        when(ordenRepository.findById("no-existe")).thenReturn(Optional.empty());

        Optional<Orden> resultado = ordenService.obtenerPorId("no-existe");

        assertFalse(resultado.isPresent());
    }

    @Test
    void crear_guardaOrdenYEnviaNotificacion() {
        ReflectionTestUtils.setField(ordenService, "notificacionesUrl",
                "http://localhost:8081/api/notificaciones");

        Orden orden = ordenEjemplo();
        orden.setId(null);
        Orden ordenGuardada = ordenEjemplo();

        when(ordenRepository.save(any(Orden.class))).thenReturn(ordenGuardada);
        when(restTemplate.postForObject(anyString(), any(), eq(String.class))).thenReturn("ok");

        Orden resultado = ordenService.crear(orden);

        assertNotNull(resultado);
        assertEquals("pendiente", resultado.getEstado());
        verify(ordenRepository).save(any(Orden.class));
        verify(restTemplate).postForObject(anyString(), any(), eq(String.class));
    }

    @Test
    void crear_continuaSiNotificacionFalla() {
        ReflectionTestUtils.setField(ordenService, "notificacionesUrl",
                "http://localhost:8081/api/notificaciones");

        Orden orden = ordenEjemplo();
        Orden ordenGuardada = ordenEjemplo();

        when(ordenRepository.save(any(Orden.class))).thenReturn(ordenGuardada);
        when(restTemplate.postForObject(anyString(), any(), eq(String.class)))
                .thenThrow(new RuntimeException("Notificaciones no disponible"));

        Orden resultado = ordenService.crear(orden);

        assertNotNull(resultado, "La orden debe guardarse aunque falle la notificacion");
        verify(ordenRepository).save(any(Orden.class));
    }

    @Test
    void eliminar_invocaDeleteById() {
        doNothing().when(ordenRepository).deleteById("o-1");

        ordenService.eliminar("o-1");

        verify(ordenRepository).deleteById("o-1");
    }
}
