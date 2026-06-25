package com.dvldigital.inventario.service;

import com.dvldigital.inventario.model.entity.Usuario;
import com.dvldigital.inventario.repository.UsuarioRepository;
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
class UsuarioServiceTest {

    @Mock
    private UsuarioRepository usuarioRepository;

    @InjectMocks
    private UsuarioService usuarioService;

    private Usuario usuarioEjemplo() {
        return new Usuario("uuid-u1", "Juan Pérez", "juan@dvldigital.com", "hash123", "e", "1", LocalDate.now());
    }

    @Test
    void obtenerTodos_retornaListaDeUsuarios() {
        when(usuarioRepository.findAll()).thenReturn(List.of(usuarioEjemplo()));

        List<Usuario> resultado = usuarioService.obtenerTodos();

        assertEquals(1, resultado.size());
        assertEquals("Juan Pérez", resultado.get(0).getNombre());
        verify(usuarioRepository).findAll();
    }

    @Test
    void obtenerPorEmail_conEmailExistente_retornaUsuario() {
        Usuario usuario = usuarioEjemplo();
        when(usuarioRepository.findByEmail("juan@dvldigital.com")).thenReturn(Optional.of(usuario));

        Optional<Usuario> resultado = usuarioService.obtenerPorEmail("juan@dvldigital.com");

        assertTrue(resultado.isPresent());
        assertEquals("juan@dvldigital.com", resultado.get().getEmail());
    }

    @Test
    void crear_guardaYRetornaUsuario() {
        Usuario usuario = usuarioEjemplo();
        when(usuarioRepository.save(usuario)).thenReturn(usuario);

        Usuario resultado = usuarioService.crear(usuario);

        assertNotNull(resultado);
        assertEquals("uuid-u1", resultado.getId());
        verify(usuarioRepository).save(usuario);
    }
}
