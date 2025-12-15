package com.example.tareas.repository;

import com.example.tareas.model.Tarea;
import com.example.tareas.model.EstadoTarea;
import com.example.tareas.model.PrioridadTarea;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import java.time.LocalDateTime;
import java.util.List;

@Repository
public interface TareaRepository extends JpaRepository<Tarea, Long> {

    // Búsqueda por estado
    List<Tarea> findByEstado(EstadoTarea estado);

    // Búsqueda por prioridad
    List<Tarea> findByPrioridad(PrioridadTarea prioridad);

    // Búsqueda por título (case insensitive)
    List<Tarea> findByTituloContainingIgnoreCase(String titulo);

    // Tareas vencidas
    @Query("SELECT t FROM Tarea t WHERE t.fechaVencimiento < :fecha AND t.estado != 'COMPLETADA'")
    List<Tarea> findTareaVencida(LocalDateTime fecha);

}
