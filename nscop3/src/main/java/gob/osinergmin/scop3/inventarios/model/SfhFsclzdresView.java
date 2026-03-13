package gob.osinergmin.scop3.inventarios.model;


import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
@Entity
@Table(name = "SFH_FSCLZDRES")
public class SfhFsclzdresView {

    @Id
    @Column(name = "ID")
    private String id;
    
    @Column(name = "CODIGO")
    private String codigo;

    @Column(name = "NOMBRES")
    private String nombres;

    @Column(name = "APELLIDOS")
    private String apellidos;

    @Column(name = "EMAIL")
    private String email;

    @Column(name = "UNDAD_ID")
    private Long undadId;

}
