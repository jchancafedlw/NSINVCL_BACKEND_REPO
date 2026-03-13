package gob.osinergmin.scop3.inventarios.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import gob.osinergmin.scop3.inventarios.model.InventarioLiquidoDetalleView;

@Repository
public interface InventarioLiquidoDetalleViewRepository extends JpaRepository<InventarioLiquidoDetalleView, Long> {
    
	@Query("SELECT i FROM InventarioLiquidoDetalleView i " +
		       "WHERE (:idAlmacenador IS NULL OR i.idAlmacenador = :idAlmacenador) " +
		       "AND (:idOperador IS NULL OR i.idOperador = :idOperador) " +
		       "AND (:codEstado IS NULL OR i.codEstado = :codEstado) " +
		       "AND (:fechaDesde IS NULL OR TO_DATE(i.fechaInventario, 'DD/MM/YYYY') >= TO_DATE(:fechaDesde, 'DD/MM/YYYY')) " +
		       "AND (:fechaHasta IS NULL OR TO_DATE(i.fechaInventario, 'DD/MM/YYYY') <= TO_DATE(:fechaHasta, 'DD/MM/YYYY'))")
		List<InventarioLiquidoDetalleView> buscarPorFiltros(
		    @Param("idAlmacenador") Long idAlmacenador,
		    @Param("idOperador") Long idOperador,
		    @Param("codEstado") String codEstado,
		    @Param("fechaDesde") String fechaDesde,
		    @Param("fechaHasta") String fechaHasta
		);
}



