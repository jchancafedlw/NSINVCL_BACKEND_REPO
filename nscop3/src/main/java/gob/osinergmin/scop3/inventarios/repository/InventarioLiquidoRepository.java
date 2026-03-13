package gob.osinergmin.scop3.inventarios.repository;

import java.util.Date;
import java.util.List;
import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import gob.osinergmin.scop3.inventarios.model.InventarioLiquido;


public interface InventarioLiquidoRepository extends JpaRepository<InventarioLiquido, Long> {
    List<InventarioLiquido> findByFechaInventario(Date fecha);
    
    @Query("SELECT i FROM InventarioLiquido i WHERE (i.fechaInventario) = (:fecha) AND i.uniOpeId = :uniOpeId")
    List<InventarioLiquido> findByFechaCreacionAndUniOpeId(@Param("fecha") Date fecha, @Param("uniOpeId") Long uniOpeId);
    
    @Query("SELECT i FROM InventarioLiquido i WHERE (i.fechaInventario) = (:fecha) AND i.uniOpeId = :uniOpeId")
    Optional<InventarioLiquido> findByFechaInventarioAndUniOpeId(Date fecha, Long uniOpeId);

    @Query("SELECT i FROM InventarioLiquido i WHERE i.fechaInventario = :fecha AND i.uniOpeId = :uniOpeId AND i.estado = '02'")
    Optional<InventarioLiquido> findByFechaUniOpeIdAndEstadoCerrado(@Param("fecha") Date fecha, @Param("uniOpeId") Long uniOpeId);

}