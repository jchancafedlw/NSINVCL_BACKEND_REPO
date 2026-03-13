package gob.osinergmin.scop3.inventarios.repository;

import gob.osinergmin.scop3.inventarios.model.SfhFsclzdresView;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface SfhFsclzdresRepository extends JpaRepository<SfhFsclzdresView, String> {
    List<SfhFsclzdresView> findByUndadId(Long undadId);
}
