package cl.kiosko.ms_auditoria3.repository;

import cl.kiosko.ms_auditoria3.model.Auditoria;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface AuditoriaRepository extends JpaRepository<Auditoria, Long> {

    List<Auditoria> findByUsuario(String usuario);

    List<Auditoria> findByEstado(String estado);

    List<Auditoria> findByEntidad(String entidad);
}
