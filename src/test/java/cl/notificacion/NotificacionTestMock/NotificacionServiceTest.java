package cl.notificacion.NotificacionTestMock;

import cl.notificacion.dto.request.NotificacionRequestDTO;
import cl.notificacion.dto.response.NotificacionResponseDTO;
import cl.notificacion.model.Notificacion;
import cl.notificacion.repository.NotificacionRepository;
import cl.notificacion.service.NotificacionService;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.util.*;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)


public class NotificacionServiceTest {

    @Mock
    private NotificacionRepository notificacionRepository;

    @InjectMocks
    private NotificacionService notificacionService;

    @Test
    void deberiaGuardarNotificacion() {
        NotificacionRequestDTO dto = NotificacionServiceMock.crearNotificacionRequest("Bienvenido al gimnasio");

        Notificacion notificacionGuardada = NotificacionServiceMock.crearNotificacion(1L, dto.getMensaje());
        when(notificacionRepository.save(any(Notificacion.class))).thenReturn(notificacionGuardada);

        NotificacionResponseDTO resultado = notificacionService.guardar(dto);

        assertEquals("Bienvenido al gimnasio", resultado.getMensaje());
        verify(notificacionRepository).save(any(Notificacion.class));
    }

    @Test
    void deberiaActualizarNotificacion() {
        Notificacion existente = NotificacionServiceMock.crearNotificacion(1L, "Mensaje antiguo");
        NotificacionRequestDTO dto = NotificacionServiceMock.crearNotificacionRequest("Mensaje actualizado");

        when(notificacionRepository.findById(1L)).thenReturn(Optional.of(existente));
        when(notificacionRepository.save(any(Notificacion.class))).thenReturn(existente);

        Optional<NotificacionResponseDTO> resultado = notificacionService.actualizar(1L, dto);

        assertTrue(resultado.isPresent());
        assertEquals("Mensaje actualizado", resultado.get().getMensaje());
        verify(notificacionRepository).findById(1L);
        verify(notificacionRepository).save(any(Notificacion.class));
    }

    @Test
    void deberiaEliminarNotificacion() {
        notificacionService.eliminar(1L);
        verify(notificacionRepository).deleteById(1L);
    }

    @Test
    void deberiaBuscarTodasLasNotificaciones() {
        Notificacion n1 = NotificacionServiceMock.crearNotificacion(1L, "Bienvenido al gimnasio");
        Notificacion n2 = NotificacionServiceMock.crearNotificacion(2L, "Recuerda tu clase de mañana");

        when(notificacionRepository.findAll()).thenReturn(List.of(n1, n2));

        List<NotificacionResponseDTO> resultado = notificacionService.buscarTodo();

        assertEquals(2, resultado.size());
        assertEquals("Bienvenido al gimnasio", resultado.get(0).getMensaje());
        verify(notificacionRepository).findAll();
    }

    @Test
    void deberiaBuscarNotificacionPorId() {
        Notificacion notificacion = NotificacionServiceMock.crearNotificacion(1L, "Recordatorio de pago");

        when(notificacionRepository.findById(1L)).thenReturn(Optional.of(notificacion));

        Optional<NotificacionResponseDTO> resultado = notificacionService.buscarPorId(1L);

        assertTrue(resultado.isPresent());
        assertEquals("Recordatorio de pago", resultado.get().getMensaje());
        verify(notificacionRepository).findById(1L);
    }


}
