package pe.edu.upeu.backend_movil.service;

import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import pe.edu.upeu.backend_movil.dto.HistoriaClinicaDTO;
import pe.edu.upeu.backend_movil.entity.HistoriaClinica;
import pe.edu.upeu.backend_movil.entity.Medico;
import pe.edu.upeu.backend_movil.entity.Paciente;
import pe.edu.upeu.backend_movil.exception.ResourceNotFoundException;
import pe.edu.upeu.backend_movil.repository.HistoriaClinicaRepository;
import pe.edu.upeu.backend_movil.repository.MedicoRepository;
import pe.edu.upeu.backend_movil.repository.PacienteRepository;

import java.util.List;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
@Slf4j
@Transactional
public class HistoriaClinicaService {

    private final HistoriaClinicaRepository historiaClinicaRepository;
    private final PacienteRepository pacienteRepository;
    private final MedicoRepository medicoRepository;

    @Transactional(readOnly = true)
    public List<HistoriaClinicaDTO> getAllHistorias() {
        log.info("Obteniendo todas las historias clínicas");
        return historiaClinicaRepository.findAll()
                .stream()
                .map(this::convertToDTO)
                .collect(Collectors.toList());
    }

    @Transactional(readOnly = true)
    public HistoriaClinicaDTO getHistoriaById(Long id) {
        log.info("Buscando historia clínica con ID: {}", id);
        HistoriaClinica historia = historiaClinicaRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Historia clínica no encontrada con ID: " + id));
        return convertToDTO(historia);
    }

    public HistoriaClinicaDTO createHistoria(HistoriaClinicaDTO dto) {
        log.info("Creando nueva historia clínica para paciente ID: {}", dto.getPacId());

        // La lógica de create/update está bien, asume que el DTO envía los IDs
        Paciente paciente = pacienteRepository.findById(dto.getPacId())
                .orElseThrow(() -> new ResourceNotFoundException("Paciente no encontrado con ID: " + dto.getPacId()));

        Medico medico = medicoRepository.findById(dto.getMedId())
                .orElseThrow(() -> new ResourceNotFoundException("Médico no encontrado con ID: " + dto.getMedId()));

        HistoriaClinica historia = HistoriaClinica.builder()
                .paciente(paciente)
                .medico(medico)
                .histFechaAtencion(dto.getHistFechaAtencion())
                .histDiagnostico(dto.getHistDiagnostico())
                .histAnalisis(dto.getHistAnalisis())
                .histTratamiento(dto.getHistTratamiento())
                .build();

        HistoriaClinica savedHistoria = historiaClinicaRepository.save(historia);
        log.info("Historia clínica creada exitosamente con ID: {}", savedHistoria.getHistId());
        return convertToDTO(savedHistoria);
    }

    public HistoriaClinicaDTO updateHistoria(Long id, HistoriaClinicaDTO dto) {
        log.info("Actualizando historia clínica con ID: {}", id);

        HistoriaClinica historia = historiaClinicaRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Historia clínica no encontrada con ID: " + id));

        Paciente paciente = pacienteRepository.findById(dto.getPacId())
                .orElseThrow(() -> new ResourceNotFoundException("Paciente no encontrado con ID: " + dto.getPacId()));

        Medico medico = medicoRepository.findById(dto.getMedId())
                .orElseThrow(() -> new ResourceNotFoundException("Médico no encontrado con ID: " + dto.getMedId()));

        historia.setPaciente(paciente);
        historia.setMedico(medico);
        historia.setHistFechaAtencion(dto.getHistFechaAtencion());
        historia.setHistDiagnostico(dto.getHistDiagnostico());
        historia.setHistAnalisis(dto.getHistAnalisis());
        historia.setHistTratamiento(dto.getHistTratamiento());

        HistoriaClinica updatedHistoria = historiaClinicaRepository.save(historia);
        log.info("Historia clínica actualizada exitosamente con ID: {}", id);
        return convertToDTO(updatedHistoria);
    }

    public void deleteHistoria(Long id) {
        log.info("Eliminando historia clínica con ID: {}", id);
        if (!historiaClinicaRepository.existsById(id)) {
            throw new ResourceNotFoundException("Historia clínica no encontrada con ID: " + id);
        }
        historiaClinicaRepository.deleteById(id);
        log.info("Historia clínica eliminada exitosamente con ID: {}", id);
    }

    // ✅ --- MÉTODO CORREGIDO 1 ---
    @Transactional(readOnly = true)
    public List<HistoriaClinicaDTO> getHistoriasByPaciente(String pacDni) { // Recibe String DNI
        log.info("Obteniendo historias del paciente con DNI: {}", pacDni);

        // 1. Buscamos al paciente por DNI usando el método del PacienteRepository
        Paciente paciente = pacienteRepository.findByPacDni(pacDni)
                .orElseThrow(() -> new ResourceNotFoundException("Paciente no encontrado con DNI: " + pacDni));

        // 2. Usamos el ID (Long) de ese paciente para buscar sus historias
        return historiaClinicaRepository.findByPaciente_PacId(paciente.getPacId())
                .stream()
                .map(this::convertToDTO)
                .collect(Collectors.toList());
    }

    // ✅ --- MÉTODO CORREGIDO 2 ---
    @Transactional(readOnly = true)
    public List<HistoriaClinicaDTO> getHistoriasByMedico(String medCmp) { // Recibe String CMP
        log.info("Obteniendo historias del médico con CMP: {}", medCmp);

        // 1. Buscamos al médico por CMP usando el método del MedicoRepository
        Medico medico = medicoRepository.findByMedCmp(medCmp)
                .orElseThrow(() -> new ResourceNotFoundException("Médico no encontrado con CMP: " + medCmp));

        // 2. Usamos el ID (Long) de ese médico para buscar sus historias
        return historiaClinicaRepository.findByMedico_MedId(medico.getMedId())
                .stream()
                .map(this::convertToDTO)
                .collect(Collectors.toList());
    }

    private HistoriaClinicaDTO convertToDTO(HistoriaClinica historia) {
        return HistoriaClinicaDTO.builder()
                .histId(historia.getHistId())
                .pacId(historia.getPaciente().getPacId())
                .pacDni(historia.getPaciente().getPacDni()) // Asumo que tu entidad Paciente tiene 'getPacDni()'
                .medId(historia.getMedico().getMedId())
                .medCmp(historia.getMedico().getMedCmp()) // Asumo que tu entidad Medico tiene 'getMedCmp()'
                .histFechaAtencion(historia.getHistFechaAtencion())
                .histDiagnostico(historia.getHistDiagnostico())
                .histAnalisis(historia.getHistAnalisis())
                .histTratamiento(historia.getHistTratamiento())
                .pacienteNombreCompleto(historia.getPaciente().getPacNombre() + " " +
                        historia.getPaciente().getPacApellidoPaterno() + " " +
                        historia.getPaciente().getPacApellidoMaterno())
                .medicoNombreCompleto(historia.getMedico().getMedNombre() + " " +
                        historia.getMedico().getMedApellidos())
                .medicoEspecialidad(historia.getMedico().getEspeNombre())
                .build();
    }
}