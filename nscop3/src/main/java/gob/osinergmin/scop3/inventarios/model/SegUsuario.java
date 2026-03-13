package gob.osinergmin.scop3.inventarios.model;

import java.util.Date;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Entity
@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
@Table(name = "SEG_USUARIO")
public class SegUsuario {
    @Id
    @Column(name = "CODIGO")
    private Integer codigo;

    @Column(name = "LOGIN")
    private String login;

    @Column(name = "NOMBRE")
    private String nombre;

}
