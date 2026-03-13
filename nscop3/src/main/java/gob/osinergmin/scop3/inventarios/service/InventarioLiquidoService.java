package gob.osinergmin.scop3.inventarios.service;

import java.util.List;

import gob.osinergmin.scop3.inventarios.dto.InventarioLiquidoDTO;
import gob.osinergmin.scop3.inventarios.model.InventarioLiquido;

public interface InventarioLiquidoService {
    List<InventarioLiquidoDTO> buscarPorFechaInventario(String fechaFormateada);
	List<InventarioLiquidoDTO> buscarPorFechaYUniOpeId(String fecha, Long uniOpeId);
	InventarioLiquido registrarInventario(InventarioLiquido inventario);
	InventarioLiquido cerrarInventarioFecha(String fecha, Long uniOpeId);

}

