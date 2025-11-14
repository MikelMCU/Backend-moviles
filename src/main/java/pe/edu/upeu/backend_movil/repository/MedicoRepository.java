package pe.edu.upeu.backend_movil.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import pe.edu.upeu.backend_movil.entity.Medico;

import java.util.Optional;

@Repository
public interface MedicoRepository extends JpaRepository<Medico, Long> {

    Optional<Medico> findByMedCmp(String medCmp);

    boolean existsByMedCmp(String medCmp);
}