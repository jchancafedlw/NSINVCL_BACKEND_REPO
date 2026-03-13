package gob.osinergmin.scop3.inventarios.job.util;

import java.time.LocalDate;
import java.util.List;

import lombok.AllArgsConstructor;
import lombok.Data;

@Data
@AllArgsConstructor
public class FechasFaltantesPorAgente {
    private Long uniopeId;
    private List<LocalDate> fechasFaltantes;
    
    @Override
    public String toString() {
        return "Agente ID: " + uniopeId + ", Fechas faltantes: " + fechasFaltantes;
    }
}