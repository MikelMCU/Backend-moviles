package pe.edu.upeu.backend_movil.entity;

import jakarta.persistence.*;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Pattern;
import jakarta.validation.constraints.Size;
import lombok.*;

import java.util.ArrayList;
import java.util.List;

@Entity
@Table(name = "pacientes")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class Paciente {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "PAC_Id")
    private Long pacId;

    @Column(name = "PAC_DNI", length = 8, nullable = false, unique = true)
    @NotBlank(message = "El DNI es obligatorio")
    @Pattern(regexp = "\\d{8}", message = "El DNI debe tener 8 dígitos")
    private String pacDni;

    @Column(name = "PAC_Nombre", length = 100, nullable = false)
    @NotBlank(message = "El nombre es obligatorio")
    @Size(min = 2, max = 100, message = "El nombre debe tener entre 2 y 100 caracteres")
    private String pacNombre;

    @Column(name = "PAC_Apellido_Paterno", length = 100, nullable = false)
    @NotBlank(message = "El apellido paterno es obligatorio")
    @Size(min = 2, max = 100, message = "El apellido paterno debe tener entre 2 y 100 caracteres")
    private String pacApellidoPaterno;

    @Column(name = "PAC_Apellido_Materno", length = 100, nullable = false)
    @NotBlank(message = "El apellido materno es obligatorio")
    @Size(min = 2, max = 100, message = "El apellido materno debe tener entre 2 y 100 caracteres")
    private String pacApellidoMaterno;

    @Column(name = "PAC_Direccion", length = 200)
    @Size(max = 200, message = "La dirección no puede exceder 200 caracteres")
    private String pacDireccion;

    @Column(name = "PAC_Telefono", length = 15)
    @Pattern(regexp = "\\d{7,15}", message = "El teléfono debe tener entre 7 y 15 dígitos")
    private String pacTelefono;

    @OneToMany(mappedBy = "paciente", cascade = CascadeType.ALL, orphanRemoval = true)
    @Builder.Default
    private List<HistoriaClinica> historiasClinicas = new ArrayList<>();
}