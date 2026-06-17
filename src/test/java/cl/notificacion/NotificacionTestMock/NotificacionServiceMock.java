package cl.notificacion.NotificacionTestMock;

import cl.notificacion.dto.request.NotificacionRequestDTO;
import cl.notificacion.dto.response.NotificacionResponseDTO;
import cl.notificacion.model.Notificacion;

public class NotificacionServiceMock {

    public static Notificacion crearNotificacion(Long id, String mensaje) {
        return new Notificacion(id, mensaje);
    }

    public static NotificacionRequestDTO crearNotificacionRequest(String mensaje) {
        return new NotificacionRequestDTO(mensaje);
    }

    public static NotificacionResponseDTO crearNotificacionResponse(Long id, String mensaje) {
        return new NotificacionResponseDTO(id, mensaje);
    }
}
