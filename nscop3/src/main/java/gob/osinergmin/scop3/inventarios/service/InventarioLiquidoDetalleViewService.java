package gob.osinergmin.scop3.inventarios.service;

import java.util.List;

import gob.osinergmin.scop3.inventarios.dto.InventarioLiquidoDetalleViewDTO;
import gob.osinergmin.scop3.inventarios.request.InventarioLiquidoFiltroRequest;

public interface InventarioLiquidoDetalleViewService {
    List<InventarioLiquidoDetalleViewDTO> buscarTodos();
    List<InventarioLiquidoDetalleViewDTO> buscarPorFiltros(InventarioLiquidoFiltroRequest filtro);
}
