package pe.edu.upeu.backend_movil.controller;

import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import pe.edu.upeu.backend_movil.entity.Paciente;
import pe.edu.upeu.backend_movil.exception.ResourceNotFoundException;
import pe.edu.upeu.backend_movil.repository.PacienteRepository;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/pacientes")
@RequiredArgsConstructor
@Slf4j
@CrossOrigin(origins = "*")
public class PacienteController {

    private final PacienteRepository pacienteRepository;

    @GetMapping
    public ResponseEntity<List<Paciente>> getAllPacientes() {
        log.info("GET /pacientes - Obteniendo todos los pacientes");
        List<Paciente> pacientes = pacienteRepository.findAll();
        return ResponseEntity.ok(pacientes);
    }

    @GetMapping("/{id}")
    public ResponseEntity<Paciente> getPacienteById(@PathVariable Long id) {
        log.info("GET /pacientes/{} - Buscando paciente por ID", id);
        Paciente paciente = pacienteRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("ID no encontrado " + id));
        return ResponseEntity.ok(paciente);
    }

    @GetMapping("/dni/{dni}")
    public ResponseEntity<Paciente> getPacienteByDni(@PathVariable String dni) {
        log.info("GET /pacientes/dni/{} - Buscando paciente por DNI", dni);
        Paciente paciente = pacienteRepository.findByPacDni(dni)
                .orElseThrow(() -> new ResourceNotFoundException("Paciente no encontrado con DNI: " + dni));

        return ResponseEntity.ok(paciente);
    }


    @PostMapping
    public ResponseEntity<Paciente> createPaciente(@Valid @RequestBody Paciente paciente) {
        log.info("POST /pacientes - Creando nuevo paciente con DNI: {}", paciente.getPacDni());
        Paciente savedPaciente = pacienteRepository.save(paciente);
        return new ResponseEntity<>(savedPaciente, HttpStatus.CREATED);
    }

    @PutMapping("/{dni}")
    public ResponseEntity<Paciente> updatePaciente(
            @PathVariable String dni,
            @Valid @RequestBody Paciente pacienteDetails) {
        log.info("PUT /pacientes/{} - Actualizando paciente", dni);

        // _v_ ¡CAMBIO AQUÍ! Usamos el método del repositorio
        Paciente paciente = pacienteRepository.findByPacDni(dni)
                .orElseThrow(() -> new ResourceNotFoundException("Paciente no encontrado con DNI: " + dni));

        paciente.setPacNombre(pacienteDetails.getPacNombre());
        paciente.setPacApellidoPaterno(pacienteDetails.getPacApellidoPaterno());
        paciente.setPacApellidoMaterno(pacienteDetails.getPacApellidoMaterno());
        paciente.setPacDireccion(pacienteDetails.getPacDireccion());
        paciente.setPacTelefono(pacienteDetails.getPacTelefono());

        Paciente updatedPaciente = pacienteRepository.save(paciente);
        return ResponseEntity.ok(updatedPaciente);
    }

    @DeleteMapping("/{dni}")
    public ResponseEntity<Map<String, Object>> deletePaciente(@PathVariable String dni) {
        log.info("DELETE /pacientes/{} - Eliminando paciente", dni);

        Paciente paciente = pacienteRepository.findByPacDni(dni)
                .orElseThrow(() -> new ResourceNotFoundException("Paciente no encontrado con DNI: " + dni));

        pacienteRepository.delete(paciente);

        Map<String, Object> response = new HashMap<>();
        response.put("message", "Paciente eliminado exitosamente");
        response.put("dni", dni);
        response.put("success", true);

        return ResponseEntity.ok(response);
    }
}