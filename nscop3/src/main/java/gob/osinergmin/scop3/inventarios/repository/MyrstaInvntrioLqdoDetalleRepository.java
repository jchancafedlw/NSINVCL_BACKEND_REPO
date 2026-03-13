package gob.osinergmin.scop3.inventarios.repository;

import java.util.List;
import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;

import gob.osinergmin.scop3.inventarios.model.MyrstaInvntrioLqdoDetalle;

public interface MyrstaInvntrioLqdoDetalleRepository extends JpaRepository<MyrstaInvntrioLqdoDetalle, Long> {
    List<MyrstaInvntrioLqdoDetalle> findByMyrstaId(Long myrstaId);
    Optional<MyrstaInvntrioLqdoDetalle> findByInventarioIdAndMyrstaId(Long inventarioId, Long myrstaId);

}