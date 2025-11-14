package pe.edu.upeu.backend_movil.entity;

import com.fasterxml.jackson.annotation.JsonFormat;
import jakarta.persistence.*;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;
import lombok.*;

import java.time.LocalDate;

@Entity
@Table(name = "historias_clinicas")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class HistoriaClinica {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "HIST_Id")
    private Long histId;

    @ManyToOne(fetch = FetchType.EAGER)
    @JoinColumn(name = "PAC_Id", nullable = false, foreignKey = @ForeignKey(name = "FK_Historia_Paciente"))
    @NotNull(message = "El paciente es obligatorio")
    private Paciente paciente;

    @ManyToOne(fetch = FetchType.EAGER)
    @JoinColumn(name = "MED_Id", nullable = false, foreignKey = @ForeignKey(name = "FK_Historia_Medico"))
    @NotNull(message = "El médico es obligatorio")
    private Medico medico;

    @Column(name = "HIST_Fecha_Atencion", nullable = false)
    @NotNull(message = "La fecha de atención es obligatoria")
    @JsonFormat(pattern = "yyyy-MM-dd")
    private LocalDate histFechaAtencion;

    @Column(name = "HIST_Diagnostico", length = 500, nullable = false)
    @NotBlank(message = "El diagnóstico es obligatorio")
    @Size(min = 10, max = 500, message = "El diagnóstico debe tener entre 10 y 500 caracteres")
    private String histDiagnostico;

    @Column(name = "HIST_Analisis", length = 1000)
    @Size(max = 1000, message = "El análisis no puede exceder 1000 caracteres")
    private String histAnalisis;

    @Column(name = "HIST_Tratamiento", length = 500, nullable = false)
    @NotBlank(message = "El tratamiento es obligatorio")
    @Size(min = 10, max = 500, message = "El tratamiento debe tener entre 10 y 500 caracteres")
    private String histTratamiento;
}