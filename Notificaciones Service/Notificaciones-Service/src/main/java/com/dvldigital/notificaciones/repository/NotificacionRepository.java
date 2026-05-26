package com.dvldigital.notificaciones.repository;

import com.dvldigital.notificaciones.model.Notificacion;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import java.util.List;

@Repository
public interface NotificacionRepository extends JpaRepository<Notificacion, String> {
    List<Notificacion> findByTipoEvento(String tipoEvento);
    List<Notificacion> findByEstado(String estado);
}