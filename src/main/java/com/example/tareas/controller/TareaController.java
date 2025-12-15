package com.example.tareas.controller;

import com.example.tareas.dto.TareaResponseDTO;
import com.example.tareas.model.EstadoTarea;
import com.example.tareas.model.PrioridadTarea;
import com.example.tareas.model.Tarea;
import com.example.tareas.service.TareaService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("api/v1/tareas")
@RequiredArgsConstructor
@CrossOrigin(origins = "*")
public class TareaController {

    private final TareaService tareaService;

    //crear tarea
    @PostMapping
    public ResponseEntity<TareaResponseDTO> crearTarea(@Valid @RequestBody Tarea tarea){
        TareaResponseDTO nuevaTarea = tareaService.crearTarea(tarea);
        return new ResponseEntity<>(nuevaTarea, HttpStatus.CREATED);
    }

    //obtener todas las tareas
    @GetMapping
    public ResponseEntity<List<TareaResponseDTO>> obtenerTareas() {
        List<TareaResponseDTO> tareas = tareaService.obtenerTodasLasTareas();
        return ResponseEntity.ok(tareas);
    }

    //obtener tarea por ID
    @GetMapping("/{id}")
    public ResponseEntity<TareaResponseDTO> obtenerById(@PathVariable Long id) {
        TareaResponseDTO tarea = tareaService.obtenerTareaById(id);
        return ResponseEntity.ok(tarea);
    }

    @PutMapping("/{id}")
    public ResponseEntity<TareaResponseDTO> actualizarTarea(@PathVariable Long id, @RequestBody Tarea tarea){
        TareaResponseDTO tareaActualizada = tareaService.actualizarTarea(id, tarea);
        return ResponseEntity.ok(tareaActualizada);
    }

    //Eliminar tarea
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> eliminarTarea(@PathVariable Long id){
        tareaService.eliminarTarea(id);
        return ResponseEntity.noContent().build();
    }

    //busca por estado
    @GetMapping("/estado/{estado}")
    public ResponseEntity<List<TareaResponseDTO>> buscarByEstado(@PathVariable EstadoTarea estado){
        List<TareaResponseDTO> tareas = tareaService.buscarEstados(estado);
        return ResponseEntity.ok(tareas);
    }

    //busca por prioridad
    @GetMapping("/prioridad/{prioridad}")
    public ResponseEntity<List<TareaResponseDTO>> buscarByPrioridad(@PathVariable PrioridadTarea prioridad){
        List<TareaResponseDTO> tareas = tareaService.buscarPrioridad(prioridad);
        return ResponseEntity.ok(tareas);
    }

    //busca por titulo
    @GetMapping("/titulo")
    public ResponseEntity<List<TareaResponseDTO>> buscarByTitulo(@RequestParam String titulo){
        List<TareaResponseDTO> tareas = tareaService.buscarTitulo(titulo);
        return ResponseEntity.ok(tareas);
    }

    //busca tareas vencidas
    @GetMapping("/vencidas")
    public ResponseEntity<List<TareaResponseDTO>> obtenerVencidas(){
        List<TareaResponseDTO> tareas = tareaService.buscarVencidas();
        return ResponseEntity.ok(tareas);
    }
}



