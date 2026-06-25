package com.dvldigital.inventario.service;

import com.dvldigital.inventario.model.entity.Producto;
import com.dvldigital.inventario.repository.ProductoRepository;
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
class ProductoServiceTest {

    @Mock
    private ProductoRepository productoRepository;

    @InjectMocks
    private ProductoService productoService;

    private Producto productoEjemplo() {
        return new Producto("uuid-1", "SKU-001", "Memoria RAM", "16GB DDR4", "ram", 89.99, "1", LocalDate.now());
    }

    @Test
    void obtenerTodos_retornaListaDeProductos() {
        when(productoRepository.findAll()).thenReturn(List.of(productoEjemplo()));

        List<Producto> resultado = productoService.obtenerTodos();

        assertEquals(1, resultado.size());
        assertEquals("SKU-001", resultado.get(0).getSku());
        verify(productoRepository).findAll();
    }

    @Test
    void obtenerPorId_conIdExistente_retornaProducto() {
        Producto producto = productoEjemplo();
        when(productoRepository.findById("uuid-1")).thenReturn(Optional.of(producto));

        Optional<Producto> resultado = productoService.obtenerPorId("uuid-1");

        assertTrue(resultado.isPresent());
        assertEquals("Memoria RAM", resultado.get().getNombre());
    }

    @Test
    void obtenerPorId_conIdInexistente_retornaVacio() {
        when(productoRepository.findById("no-existe")).thenReturn(Optional.empty());

        Optional<Producto> resultado = productoService.obtenerPorId("no-existe");

        assertFalse(resultado.isPresent());
    }

    @Test
    void crear_guardaYRetornaProducto() {
        Producto producto = productoEjemplo();
        when(productoRepository.save(producto)).thenReturn(producto);

        Producto resultado = productoService.crear(producto);

        assertNotNull(resultado);
        assertEquals("SKU-001", resultado.getSku());
        verify(productoRepository).save(producto);
    }

    @Test
    void eliminar_invocaDeleteById() {
        doNothing().when(productoRepository).deleteById("uuid-1");

        productoService.eliminar("uuid-1");

        verify(productoRepository).deleteById("uuid-1");
    }
}
