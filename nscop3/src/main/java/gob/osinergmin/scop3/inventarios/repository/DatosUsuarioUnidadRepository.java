package gob.osinergmin.scop3.inventarios.repository;

import gob.osinergmin.scop3.inventarios.model.DatosUsuarioUnidad;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
public interface DatosUsuarioUnidadRepository extends JpaRepository<DatosUsuarioUnidad, Long> {

    @Query("SELECT u FROM DatosUsuarioUnidad u WHERE UPPER(u.login) = UPPER(:login)")
    Optional<DatosUsuarioUnidad> obtenerPorLogin(@Param("login") String login);
}
