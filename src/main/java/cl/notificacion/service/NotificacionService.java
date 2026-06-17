package cl.notificacion.service;

import cl.notificacion.dto.request.NotificacionRequestDTO;
import cl.notificacion.dto.response.NotificacionResponseDTO;
import cl.notificacion.model.*;
import cl.notificacion.repository.NotificacionRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class NotificacionService {

    private final NotificacionRepository notificacionRepository;

    private NotificacionResponseDTO mapToDTO(Notificacion n) {
        return new NotificacionResponseDTO(
                n.getId(),
                n.getMensaje()
        );
    }

    public Optional<NotificacionResponseDTO> buscarPorId(Long id){
        return notificacionRepository.findById(id).map(this::mapToDTO);

    }

    public void eliminar(Long id){
        notificacionRepository.deleteById(id);
    }

    public NotificacionResponseDTO guardar(NotificacionRequestDTO dto){
        Notificacion notificacion = new Notificacion(
                null,
                dto.getMensaje()
        );
        return mapToDTO(notificacionRepository.save(notificacion));
    }

    public List<NotificacionResponseDTO> buscarTodo(){
        return notificacionRepository.findAll().stream().map(this::mapToDTO).collect(Collectors.toList());
    }

    public Optional<NotificacionResponseDTO> actualizar(Long id, NotificacionRequestDTO dto) {
        return notificacionRepository.findById(id).map(existente -> {
            existente.setMensaje(dto.getMensaje());
            return mapToDTO(notificacionRepository.save(existente));
        });
    }
}