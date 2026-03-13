package gob.osinergmin.scop3.inventarios.repository;

import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;

import gob.osinergmin.scop3.inventarios.model.DetalleInventarioLiquido;

public interface DetalleInventarioLiquidoRepository extends JpaRepository<DetalleInventarioLiquido, Long> {
	Optional<DetalleInventarioLiquido> findByMyrstaInventarioIdAndProductoId(Long myrstaInventarioId, Long productoId);

}
