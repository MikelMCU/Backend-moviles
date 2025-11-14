package pe.edu.upeu.backend_movil.controller;

import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import pe.edu.upeu.backend_movil.dto.HistoriaClinicaDTO;
import pe.edu.upeu.backend_movil.service.HistoriaClinicaService;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/historias-clinicas")
@RequiredArgsConstructor
@Slf4j
@CrossOrigin(origins = "*")
public class HistoriaClinicaController {

    private final HistoriaClinicaService historiaClinicaService;

    @GetMapping
    public ResponseEntity<List<HistoriaClinicaDTO>> getAllHistorias() {
        log.info("GET /historias-clinicas - Obteniendo todas las historias clínicas");
        List<HistoriaClinicaDTO> historias = historiaClinicaService.getAllHistorias();
        return ResponseEntity.ok(historias);
    }

    @GetMapping("/{id}")
    public ResponseEntity<HistoriaClinicaDTO> getHistoriaById(@PathVariable Long id) {
        log.info("GET /historias-clinicas/{} - Obteniendo historia clínica por ID", id);
        HistoriaClinicaDTO historia = historiaClinicaService.getHistoriaById(id);
        return ResponseEntity.ok(historia);
    }

    @PostMapping
    public ResponseEntity<HistoriaClinicaDTO> createHistoria(
            @Valid @RequestBody HistoriaClinicaDTO historiaDTO) {
        log.info("POST /historias-clinicas - Creando nueva historia clínica");
        HistoriaClinicaDTO createdHistoria = historiaClinicaService.createHistoria(historiaDTO);
        return new ResponseEntity<>(createdHistoria, HttpStatus.CREATED);
    }

    @PutMapping("/{id}")
    public ResponseEntity<HistoriaClinicaDTO> updateHistoria(
            @PathVariable Long id,
            @Valid @RequestBody HistoriaClinicaDTO historiaDTO) {
        log.info("PUT /historias-clinicas/{} - Actualizando historia clínica", id);
        HistoriaClinicaDTO updatedHistoria = historiaClinicaService.updateHistoria(id, historiaDTO);
        return ResponseEntity.ok(updatedHistoria);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Map<String, Object>> deleteHistoria(@PathVariable Long id) {
        log.info("DELETE /historias-clinicas/{} - Eliminando historia clínica", id);
        historiaClinicaService.deleteHistoria(id);

        Map<String, Object> response = new HashMap<>();
        response.put("message", "Historia clínica eliminada exitosamente");
        response.put("id", id);
        response.put("success", true);

        return ResponseEntity.ok(response);
    }

    @GetMapping("/paciente/{pacDni}")
    public ResponseEntity<List<HistoriaClinicaDTO>> getHistoriasByPaciente(
            @PathVariable String pacDni) {
        log.info("GET /historias-clinicas/paciente/{} - Obteniendo historias por paciente", pacDni);
        List<HistoriaClinicaDTO> historias = historiaClinicaService.getHistoriasByPaciente(pacDni);
        return ResponseEntity.ok(historias);
    }

    @GetMapping("/medico/{medCmp}")
    public ResponseEntity<List<HistoriaClinicaDTO>> getHistoriasByMedico(
            @PathVariable String medCmp) {
        log.info("GET /historias-clinicas/medico/{} - Obteniendo historias por médico", medCmp);
        List<HistoriaClinicaDTO> historias = historiaClinicaService.getHistoriasByMedico(medCmp);
        return ResponseEntity.ok(historias);
    }
}