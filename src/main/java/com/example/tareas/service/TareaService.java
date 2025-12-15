package com.example.tareas.service;

import com.example.tareas.dto.TareaResponseDTO;
import com.example.tareas.exception.ResourceNotFoundException;
import com.example.tareas.model.EstadoTarea;
import com.example.tareas.model.PrioridadTarea;
import com.example.tareas.model.Tarea;
import com.example.tareas.repository.TareaRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDateTime;
import java.util.List;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
@Transactional
public class TareaService {

    private final TareaRepository tareaRepository;


    //crear tarea
    public TareaResponseDTO crearTarea(Tarea tarea) {
        Tarea tareaSave = tareaRepository.save(tarea);
        return convertirADTO(tareaSave);
    }

    //obtener todas las tareas
    @Transactional(readOnly = true)
    public List<TareaResponseDTO> obtenerTodasLasTareas() {
        return tareaRepository.findAll()
                .stream()
                .map(this::convertirADTO)
                .collect(Collectors.toList());
    }

    //obtener por id
    @Transactional(readOnly = true)
    public TareaResponseDTO obtenerTareaById(Long id){
        Tarea tarea = tareaRepository.findById(id)
                .orElseThrow(()-> new ResourceNotFoundException("Tarea no encontrada con id: " + id));
        return convertirADTO(tarea);
    }

    //actualizar tarea
    public TareaResponseDTO actualizarTarea(Long id, Tarea tareaActualizada){
        Tarea tareExistente = tareaRepository.findById(id)
                .orElseThrow(()-> new ResourceNotFoundException("Tarea no encontrada con id: " + id));

        //actualizar los campos no nulos
        if (tareaActualizada.getTitulo() != null){
            tareExistente.setTitulo(tareaActualizada.getTitulo());
        }
        if (tareaActualizada.getDescripcion() != null){
            tareExistente.setDescripcion(tareaActualizada.getDescripcion());
        }
        if (tareaActualizada.getEstado() != null){
            tareExistente.setEstado(tareaActualizada.getEstado());
        }
        if (tareaActualizada.getPrioridad() != null){
            tareExistente.setPrioridad(tareaActualizada.getPrioridad());
        }
        if (tareaActualizada.getFechaVencimiento() != null){
            tareExistente.setFechaVencimiento(tareaActualizada.getFechaVencimiento());
        }

        Tarea tareaSave = tareaRepository.save(tareExistente);
        return convertirADTO(tareaSave);
    }

    //eliminar tarea
    public void eliminarTarea(Long id){
        if (!tareaRepository.existsById(id)){
            throw new ResourceNotFoundException("Tarea no encontrada con id: " + id);
        }
        tareaRepository.deleteById(id);
    }

    //obtener por estado
    @Transactional(readOnly = true)
    public List<TareaResponseDTO> buscarEstados(EstadoTarea estado){
        return tareaRepository.findByEstado(estado)
                .stream()
                .map(this::convertirADTO)
                .collect(Collectors.toList());
    }

    //obtener por prioridad
    @Transactional(readOnly = true)
    public List<TareaResponseDTO> buscarPrioridad(PrioridadTarea prioridad){
        return tareaRepository.findByPrioridad(prioridad)
                .stream()
                .map(this::convertirADTO)
                .collect(Collectors.toList());
    }

    //obtener por titulo
    @Transactional(readOnly = true)
    public List<TareaResponseDTO> buscarTitulo(String titulo){
        return tareaRepository.findByTituloContainingIgnoreCase(titulo)
                .stream()
                .map(this::convertirADTO)
                .collect(Collectors.toList());
    }

    //obtener tareas vencidas
    @Transactional(readOnly = true)
    public List<TareaResponseDTO> buscarVencidas(){
        return tareaRepository.findTareaVencida(LocalDateTime.now())
                .stream()
                .map(this::convertirADTO)
                .collect(Collectors.toList());
    }


    //Metodo para convertir
    private TareaResponseDTO convertirADTO(Tarea tarea) {
        return new TareaResponseDTO(
                tarea.getId(),
                tarea.getTitulo(),
                tarea.getDescripcion(),
                tarea.getEstado(),
                tarea.getPrioridad(),
                tarea.getFechaVencimiento(),
                tarea.getFechaCreacion(),
                tarea.getFechaActualizacion()
        );
    }
}
