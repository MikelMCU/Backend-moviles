package pe.edu.upeu.backend_movil.entity;

import jakarta.persistence.*;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Pattern;
import jakarta.validation.constraints.Size;
import lombok.*;

import java.util.ArrayList;
import java.util.List;

@Entity
@Table(name = "medicos")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class Medico {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "MED_Id")
    private Long medId;

    @Column(name = "MED_Cmp", length = 10, nullable = false, unique = true)
    @NotBlank(message = "El CMP es obligatorio")
    @Pattern(regexp = "\\d{5,10}", message = "El CMP debe tener entre 5 y 10 dígitos")
    private String medCmp;

    @Column(name = "MED_Nombre", length = 100, nullable = false)
    @NotBlank(message = "El nombre es obligatorio")
    @Size(min = 2, max = 100, message = "El nombre debe tener entre 2 y 100 caracteres")
    private String medNombre;

    @Column(name = "MED_Apellidos", length = 200, nullable = false)
    @NotBlank(message = "Los apellidos son obligatorios")
    @Size(min = 2, max = 200, message = "Los apellidos deben tener entre 2 y 200 caracteres")
    private String medApellidos;

    @Column(name = "ESPE_Nombre", length = 100, nullable = false)
    @NotBlank(message = "La especialidad es obligatoria")
    @Size(min = 3, max = 100, message = "La especialidad debe tener entre 3 y 100 caracteres")
    private String espeNombre;

    @OneToMany(mappedBy = "medico", cascade = CascadeType.ALL, orphanRemoval = true)
    @Builder.Default
    private List<HistoriaClinica> historiasClinicas = new ArrayList<>();
}