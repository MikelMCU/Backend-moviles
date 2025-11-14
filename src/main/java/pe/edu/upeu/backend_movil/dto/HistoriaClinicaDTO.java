package pe.edu.upeu.backend_movil.dto;

import com.fasterxml.jackson.annotation.JsonFormat;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;
import lombok.*;

import java.time.LocalDate;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class HistoriaClinicaDTO {

    private Long histId;

    @NotNull(message = "El ID del paciente es obligatorio")
    private Long pacId;

    @NotNull(message = "El ID del médico es obligatorio")
    private Long medId;

    @NotNull(message = "La fecha de atención es obligatoria")
    @JsonFormat(pattern = "yyyy-MM-dd")
    private LocalDate histFechaAtencion;

    @NotBlank(message = "El diagnóstico es obligatorio")
    @Size(min = 10, max = 500, message = "El diagnóstico debe tener entre 10 y 500 caracteres")
    private String histDiagnostico;

    @Size(max = 1000, message = "El análisis no puede exceder 1000 caracteres")
    private String histAnalisis;

    @NotBlank(message = "El tratamiento es obligatorio")
    @Size(min = 10, max = 500, message = "El tratamiento debe tener entre 10 y 500 caracteres")
    private String histTratamiento;

    private String pacDni;
    private String pacienteNombreCompleto;

    private String medCmp;
    private String medicoNombreCompleto;
    private String medicoEspecialidad;
}