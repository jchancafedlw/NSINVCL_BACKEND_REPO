package gob.osinergmin.scop3.inventarios.repository;

import gob.osinergmin.scop3.inventarios.model.AgenteOpeAlm;

import java.util.List;
import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;

public interface AgenteOpeAlmRepository extends JpaRepository<AgenteOpeAlm, Long> {
    List<AgenteOpeAlm> findByEstado(String estado);
    List<AgenteOpeAlm> findByEstadoOrderByIdDesc(String activo);
    Optional<AgenteOpeAlm> findByUniOpeId(Long uniOpeId);
	List<AgenteOpeAlm> findByUniOpePadreId(Long uniOpeId);
	List<AgenteOpeAlm> findByEstadoAndUniOpePadreIdIsNotNull(String estado);

}