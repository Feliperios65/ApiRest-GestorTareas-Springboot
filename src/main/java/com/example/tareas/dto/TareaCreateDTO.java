package com.example.tareas.dto;

import com.example.tareas.model.EstadoTarea;
import com.example.tareas.model.PrioridadTarea;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDateTime;

//Crear Tareas
@Data
@NoArgsConstructor
@AllArgsConstructor
class TareaCreateDTO {

    @NotBlank(message = "El titulo es obligatorio")
    @Size(min = 3, max = 100, message = "El titulo debe de tener entre 3 y 100 caracteres")
    private String titulo;

    @Size(max = 500, message = "La description no puede exceder 500 caracteres")
    private String descripcion;

    @NotNull(message = "El estado es obligatorio")
    private EstadoTarea estado;

    @NotNull(message = "La prioridad es obligatoria")
    private PrioridadTarea prioridad;

    private LocalDateTime fechaVencimiento;
}
