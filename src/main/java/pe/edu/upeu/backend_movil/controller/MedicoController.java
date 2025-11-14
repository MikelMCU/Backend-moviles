package pe.edu.upeu.backend_movil.controller;

import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import pe.edu.upeu.backend_movil.entity.Medico;
import pe.edu.upeu.backend_movil.exception.ResourceNotFoundException;
import pe.edu.upeu.backend_movil.repository.MedicoRepository;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/medicos")
@RequiredArgsConstructor
@Slf4j
@CrossOrigin(origins = "*")
public class MedicoController {

    private final MedicoRepository medicoRepository;

    @GetMapping
    public ResponseEntity<List<Medico>> getAllMedicos() {
        log.info("GET /medicos - Obteniendo todos los médicos");
        List<Medico> medicos = medicoRepository.findAll();
        return ResponseEntity.ok(medicos);
    }

    @GetMapping("/{cmp}")
    public ResponseEntity<Medico> getMedicoByCmp(@PathVariable String cmp) {
        log.info("GET /medicos/{} - Buscando médico por CMP", cmp);

        Medico medico = medicoRepository.findByMedCmp(cmp)
                .orElseThrow(() -> new ResourceNotFoundException("Médico no encontrado con CMP: " + cmp));
        return ResponseEntity.ok(medico);
    }

    @PostMapping
    public ResponseEntity<Medico> createMedico(@Valid @RequestBody Medico medico) {
        log.info("POST /medicos - Creando nuevo médico con CMP: {}", medico.getMedCmp());
        Medico savedMedico = medicoRepository.save(medico);
        return new ResponseEntity<>(savedMedico, HttpStatus.CREATED);
    }

    @PutMapping("/{cmp}")
    public ResponseEntity<Medico> updateMedico(
            @PathVariable String cmp,
            @Valid @RequestBody Medico medicoDetails) {
        log.info("PUT /medicos/{} - Actualizando médico", cmp);

        Medico medico = medicoRepository.findByMedCmp(cmp)
                .orElseThrow(() -> new ResourceNotFoundException("Médico no encontrado con CMP: " + cmp));

        medico.setMedNombre(medicoDetails.getMedNombre());
        medico.setMedApellidos(medicoDetails.getMedApellidos());
        medico.setEspeNombre(medicoDetails.getEspeNombre());

        Medico updatedMedico = medicoRepository.save(medico);
        return ResponseEntity.ok(updatedMedico);
    }

    @DeleteMapping("/{cmp}")
    public ResponseEntity<Map<String, Object>> deleteMedico(@PathVariable String cmp) {
        log.info("DELETE /medicos/{} - Eliminando médico", cmp);

        Medico medico = medicoRepository.findByMedCmp(cmp)
                .orElseThrow(() -> new ResourceNotFoundException("Médico no encontrado con CMP: " + cmp));

        medicoRepository.delete(medico);

        Map<String, Object> response = new HashMap<>();
        response.put("message", "Médico eliminado exitosamente");
        response.put("cmp", cmp);
        response.put("success", true);

        return ResponseEntity.ok(response);
    }


    @GetMapping("/id/{id}")
    public ResponseEntity<Medico> getMedicoById(@PathVariable Long id) {
        log.info("GET /medicos/id/{} - Buscando médico por ID", id);
        Medico medico = medicoRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Médico no encontrado con ID: " + id));
        return ResponseEntity.ok(medico);
    }
}