package com.dvldigital.notificaciones.controller;

import com.dvldigital.notificaciones.model.Notificacion;
import com.dvldigital.notificaciones.service.NotificacionService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import java.time.LocalDate;
import java.util.List;
import java.util.Optional;

@RestController
@RequestMapping("/api/notificaciones")
public class NotificacionController {
    
    @Autowired
    private NotificacionService notificacionService;
    
    @GetMapping
    public ResponseEntity<List<Notificacion>> obtenerTodos() {
        return ResponseEntity.ok(notificacionService.obtenerTodos());
    }
    
    @GetMapping("/{id}")
    public ResponseEntity<Notificacion> obtenerPorId(@PathVariable String id) {
        Optional<Notificacion> notificacion = notificacionService.obtenerPorId(id);
        return notificacion.map(ResponseEntity::ok)
                .orElseGet(() -> ResponseEntity.notFound().build());
    }
    
    @PostMapping
    public ResponseEntity<Notificacion> crear(@RequestBody Notificacion notificacion) {
        notificacion.setFechaCreacion(LocalDate.now());
        notificacion.setEstado("pendiente");
        return ResponseEntity.status(HttpStatus.CREATED).body(notificacionService.crear(notificacion));
    }
    
    @GetMapping("/evento/{tipoEvento}")
    public ResponseEntity<List<Notificacion>> obtenerPorEvento(@PathVariable String tipoEvento) {
        return ResponseEntity.ok(notificacionService.obtenerPorTipoEvento(tipoEvento));
    }
    
    @GetMapping("/estado/{estado}")
    public ResponseEntity<List<Notificacion>> obtenerPorEstado(@PathVariable String estado) {
        return ResponseEntity.ok(notificacionService.obtenerPorEstado(estado));
    }
    
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> eliminar(@PathVariable String id) {
        notificacionService.eliminar(id);
        return ResponseEntity.noContent().build();
    }
}