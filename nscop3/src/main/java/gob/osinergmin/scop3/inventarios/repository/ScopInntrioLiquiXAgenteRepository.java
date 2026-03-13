package gob.osinergmin.scop3.inventarios.repository;

import gob.osinergmin.scop3.inventarios.model.ScopInntrioLiquiXAgenteView;

import java.util.Date;
import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

@Repository
public interface ScopInntrioLiquiXAgenteRepository extends JpaRepository<ScopInntrioLiquiXAgenteView, Long> {
	
	@Query("SELECT DISTINCT v.fechaInventario FROM ScopInntrioLiquiXAgenteView v WHERE v.uniopeId = :uniopeId AND v.fechaInventario IS NOT NULL")
	List<Date> findFechasInventarioByUniopeId(@Param("uniopeId") Long uniopeId);

    @Query(value = """
            SELECT * 
            FROM SCOP_INNTRIO_LIQUI_X_AGENTE_VW 
            WHERE FCHA_INVNTRIO < TO_DATE(:fecha, 'DD-MM-YYYY') 
              AND UNIOPE_PADRE_ID IS NOT NULL 
              AND ESTDO = '01'
            """, nativeQuery = true)
        List<ScopInntrioLiquiXAgenteView> findInventariobyEstado(
            @Param("fecha") String fecha
        );
}
