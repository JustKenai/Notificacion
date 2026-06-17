package cl.notificacion.repository;

import cl.notificacion.model.Notificacion;
import org.springframework.data.jpa.repository.JpaRepository;


/*
 * JpaRepository<Entidad, TipoPK> hereda:
 * save()        → INSERT o UPDATE automático
 * findById()    → SELECT WHERE id = ?
 * findAll()     → SELECT * FROM categorias
 * deleteById()  → DELETE WHERE id = ?
 * count()       → SELECT COUNT(*)
 * existsById()  → comprueba si existe un id
 * */

public interface NotificacionRepository extends JpaRepository<Notificacion, Long> {

}
