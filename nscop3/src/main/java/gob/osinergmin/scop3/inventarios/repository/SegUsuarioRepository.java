package gob.osinergmin.scop3.inventarios.repository;

import java.util.Optional;

import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import gob.osinergmin.scop3.inventarios.model.SegUsuario;

import org.springframework.data.jpa.repository.JpaRepository;

@Repository
public interface SegUsuarioRepository extends JpaRepository<SegUsuario, Integer> {

    @Query(value = "SELECT SU.LOGIN, SU.NOMBRE, UO.UUO_TIPUSU " +
                   "FROM SEG_USUARIO SU " +
                   "JOIN USUA_UNOP_UUO UO ON SU.CODIGO = UO.UUO_USUAID " +
                   "WHERE UPPER(SU.LOGIN) = UPPER(:login) AND ROWNUM = 1",
           nativeQuery = true)
    Optional<Object> findDatosUsuarioByLogin(@Param("login") String login);
}
