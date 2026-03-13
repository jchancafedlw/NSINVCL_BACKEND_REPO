package gob.osinergmin.scop3.inventarios.service.impl;

import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.List;
import java.util.stream.Collectors;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.context.request.RequestContextHolder;
import org.springframework.web.context.request.ServletRequestAttributes;
import org.springframework.web.server.ResponseStatusException;

import gob.osinergmin.scop3.inventarios.dto.InventarioLiquidoDTO;
import gob.osinergmin.scop3.inventarios.exception.DataNotFoundException;
import gob.osinergmin.scop3.inventarios.mapper.InventarioLiquidoMapper;
import gob.osinergmin.scop3.inventarios.model.InventarioLiquido;
import gob.osinergmin.scop3.inventarios.repository.InventarioLiquidoRepository;
import gob.osinergmin.scop3.inventarios.service.InventarioLiquidoService;
import gob.osinergmin.scop3.inventarios.util.Constantes;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpSession;

@Service
public class InventarioLiquidoServiceImpl implements InventarioLiquidoService {

    private static final String FORMATO_FECHA = "dd/MM/yyyy";
    private static final String ESTADO_ACTIVO = "A";
    private static final String HEADER_X_FORWARDED_FOR = "X-Forwarded-For";
    private static final String SESSION_USUARIO = "usuario";
    private static final String ERROR_SESION_INVALIDA = "Sesion no válida o expirada";
    private static final String ERROR_FORMATO_FECHA = "Formato de fecha inválido. Debe ser dd-MM-yyyy";

    private final InventarioLiquidoRepository repository;
    private final ThreadLocal<SimpleDateFormat> dateFormatter;

    @Autowired
    public InventarioLiquidoServiceImpl(InventarioLiquidoRepository repository) {
        this.repository = repository;
        this.dateFormatter = ThreadLocal.withInitial(() -> new SimpleDateFormat(FORMATO_FECHA));
    }

    @Override
    public List<InventarioLiquidoDTO> buscarPorFechaInventario(String fechaFormateada) {
        //validarSesion();
        Date fecha = parsearFecha(fechaFormateada);
        
        return repository.findByFechaInventario(fecha).stream()
                .map(InventarioLiquidoMapper::toDto)
                .collect(Collectors.toList());
    }

    @Override
    public List<InventarioLiquidoDTO> buscarPorFechaYUniOpeId(String fechaStr, Long uniOpeId) {
        Date fecha = parsearFecha(fechaStr);
        
        List<InventarioLiquido> inventarios = repository.findByFechaCreacionAndUniOpeId(fecha, uniOpeId);
        
        return inventarios.stream()
                .map(InventarioLiquidoMapper::toDto)
                .collect(Collectors.toList());
    }

    @Override
    @Transactional
    public InventarioLiquido registrarInventario(InventarioLiquido inventario) {
        if (inventario == null) {
            throw new IllegalArgumentException("El inventario no puede ser null");
        }

        Date ahora = new Date();
        inventario.setFechaCreacion(ahora);
        inventario.setEstado(ESTADO_ACTIVO);
        
        return repository.save(inventario);
    }

    @Override
    @Transactional
    public InventarioLiquido cerrarInventarioFecha(String fechaStr, Long uniOpeId) {
        //validarSesion();
        validarParametros(fechaStr, uniOpeId);
        
        Date fechaInventario = parsearFecha(fechaStr);
        
        InventarioLiquido inventario = repository
                .findByFechaInventarioAndUniOpeId(fechaInventario, uniOpeId)
                .orElseThrow(() -> new DataNotFoundException(
                    String.format("No se encontro el inventario para la fecha: %s y uniOpeId: %s", 
                    fechaStr, uniOpeId)));

        inventario.setFechaCierre(new Date());
        inventario.setEstado(Constantes.COD_PRESENTADO);//cambiar a constante
        return repository.save(inventario);
    }

    private void validarSesion() {
        HttpServletRequest httpRequest = obtenerHttpRequest();
        HttpSession session = httpRequest.getSession(false);
        
        // Obtener IP para futuros logs de auditoría
        String ip = httpRequest.getHeader(HEADER_X_FORWARDED_FOR);
        
        if (session == null || session.getAttribute(SESSION_USUARIO) == null) {
            throw new ResponseStatusException(HttpStatus.UNAUTHORIZED, ERROR_SESION_INVALIDA);
        }
    }

    private HttpServletRequest obtenerHttpRequest() {
        ServletRequestAttributes attributes = (ServletRequestAttributes) RequestContextHolder.getRequestAttributes();
        if (attributes == null) {
            throw new ResponseStatusException(HttpStatus.INTERNAL_SERVER_ERROR, 
                "No se pudo obtener el contexto de la peticion");
        }
        return attributes.getRequest();
    }

    private Date parsearFecha(String fechaStr) {
        if (fechaStr == null || fechaStr.trim().isEmpty()) {
            throw new IllegalArgumentException("La fecha no puede estar vacía");
        }

        try {
            return dateFormatter.get().parse(fechaStr);
        } catch (ParseException e) {
            throw new IllegalArgumentException(ERROR_FORMATO_FECHA + ". Fecha proporcionada: " + fechaStr);
        }
    }

    private void validarParametros(String fechaStr, Long uniOpeId) {
        if (fechaStr == null || fechaStr.trim().isEmpty()) {
            throw new IllegalArgumentException("La fecha no puede estar vacía");
        }
        
        if (uniOpeId == null || uniOpeId <= 0) {
            throw new IllegalArgumentException("El uniOpeId debe ser un valor positivo");
        }
    }
}