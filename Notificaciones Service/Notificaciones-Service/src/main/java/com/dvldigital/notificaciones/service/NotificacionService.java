package com.dvldigital.notificaciones.service;

import com.dvldigital.notificaciones.model.Notificacion;
import com.dvldigital.notificaciones.repository.NotificacionRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import java.util.List;
import java.util.Optional;

@Service
public class NotificacionService {

    @Autowired
    private NotificacionRepository notificacionRepository;

    public List<Notificacion> obtenerTodos() {
        return notificacionRepository.findAll();
    }

    public Optional<Notificacion> obtenerPorId(String id) {
        return notificacionRepository.findById(id);
    }

    @Transactional
    public Notificacion crear(Notificacion notificacion) {
        return notificacionRepository.save(notificacion);
    }

    public List<Notificacion> obtenerPorTipoEvento(String tipoEvento) {
        return notificacionRepository.findByTipoEvento(tipoEvento);
    }

    public List<Notificacion> obtenerPorEstado(String estado) {
        return notificacionRepository.findByEstado(estado);
    }

    @Transactional
    public void eliminar(String id) {
        notificacionRepository.deleteById(id);
    }
}
