package pe.edu.upeu.backend_movil.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;
import pe.edu.upeu.backend_movil.entity.HistoriaClinica;

import java.util.List;

@Repository
public interface HistoriaClinicaRepository extends JpaRepository<HistoriaClinica, Long> {

    List<HistoriaClinica> findByPaciente_PacId(Long pacId);

    List<HistoriaClinica> findByMedico_MedId(Long medId);

    @Query("SELECT h FROM HistoriaClinica h WHERE h.paciente.pacId = :pacId ORDER BY h.histFechaAtencion DESC")
    List<HistoriaClinica> findHistoriasByPacienteOrderByFecha(Long pacId);

    @Query("SELECT h FROM HistoriaClinica h WHERE h.paciente.pacDni = :pacDni ORDER BY h.histFechaAtencion DESC")
    List<HistoriaClinica> findHistoriasByPacienteDniOrderByFecha(String pacDni);
}