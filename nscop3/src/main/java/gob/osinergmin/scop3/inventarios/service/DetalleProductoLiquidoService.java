package gob.osinergmin.scop3.inventarios.service;

import java.math.BigDecimal;
import java.util.List;

import gob.osinergmin.scop3.inventarios.dto.DetalleProductoLiquidoDTO;
import gob.osinergmin.scop3.inventarios.request.DetalleProductoRequest;
import gob.osinergmin.scop3.inventarios.request.InventarioRequest;

public interface DetalleProductoLiquidoService {
    List<DetalleProductoLiquidoDTO> obtenerDetalle(DetalleProductoRequest request);

	public void registrarInventarioCompleto(InventarioRequest request);

	public void actualizarInventarioCompleto(InventarioRequest request);
}