package gob.osinergmin.scop3.inventarios.repository;

import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;

import gob.osinergmin.scop3.inventarios.model.SfhUnddesOprtvas;

public interface SfhUnddesOprtvasRepository extends JpaRepository<SfhUnddesOprtvas, Long> {
    Optional<SfhUnddesOprtvas> findByCodigoOsinerg(String codigoOsinerg);
    Optional<SfhUnddesOprtvas> findByUniOpeId(Long uniOpeId); 

}
