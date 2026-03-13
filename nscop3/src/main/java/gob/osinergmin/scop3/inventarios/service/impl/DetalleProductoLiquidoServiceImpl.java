package gob.osinergmin.scop3.inventarios.service.impl;

import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Date;
import java.util.List;
import java.util.Map;
import java.util.Optional;
import java.util.stream.Collectors;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import gob.osinergmin.scop3.inventarios.dto.DetalleProductoLiquidoDTO;
import gob.osinergmin.scop3.inventarios.exception.DataNotFoundException;
import gob.osinergmin.scop3.inventarios.exception.DuplicateEntityException;
import gob.osinergmin.scop3.inventarios.job.util.EnviarMail;
import gob.osinergmin.scop3.inventarios.mapper.DetalleProductoLiquidoMapper;
import gob.osinergmin.scop3.inventarios.model.DetalleInventarioLiquido;
import gob.osinergmin.scop3.inventarios.model.InventarioLiquido;
import gob.osinergmin.scop3.inventarios.model.MyrstaInvntrioLqdoDetalle;
import gob.osinergmin.scop3.inventarios.repository.DetalleInventarioLiquidoRepository;
import gob.osinergmin.scop3.inventarios.repository.DetalleProductoLiquidoRepository;
import gob.osinergmin.scop3.inventarios.repository.InventarioLiquidoRepository;
import gob.osinergmin.scop3.inventarios.repository.MyrstaInvntrioLqdoDetalleRepository;
import gob.osinergmin.scop3.inventarios.request.DetalleProductoRequest;
import gob.osinergmin.scop3.inventarios.request.InventarioRequest;
import gob.osinergmin.scop3.inventarios.service.DetalleProductoLiquidoService;
import gob.osinergmin.scop3.inventarios.util.Util;

import java.text.ParseException;
import java.time.format.DateTimeFormatter;

@Service
public class DetalleProductoLiquidoServiceImpl implements DetalleProductoLiquidoService {

	private static final String FORMATO_FECHA = "dd/MM/yyyy";
	private static final String USUARIO_SISTEMA = "sistemas";
	private static final String ESTADO_ACTIVO = "01";
	private static final String ERROR_FORMATO_FECHA = "Formato de fecha inválido. Se espera dd-MM-yyyy";

	private final DetalleProductoLiquidoRepository repository;
	private final InventarioLiquidoRepository inventarioRepo;
	private final MyrstaInvntrioLqdoDetalleRepository myrstaRepo;
	private final DetalleInventarioLiquidoRepository detalleRepo;
	private final DateTimeFormatter fechaFormatter;

	public DetalleProductoLiquidoServiceImpl(DetalleProductoLiquidoRepository repository,
			InventarioLiquidoRepository inventarioRepo, MyrstaInvntrioLqdoDetalleRepository myrstaRepo,
			DetalleInventarioLiquidoRepository detalleRepo) {
		this.repository = repository;
		this.inventarioRepo = inventarioRepo;
		this.myrstaRepo = myrstaRepo;
		this.detalleRepo = detalleRepo;
		this.fechaFormatter = DateTimeFormatter.ofPattern(FORMATO_FECHA);
	}

	@Override
	public List<DetalleProductoLiquidoDTO> obtenerDetalle(DetalleProductoRequest request) {
		////Util.validarSesion();

		Date fecha = parsearFecha(request.getFecha());
		String uniOpeIdStr = request.getUniOpeIdPadre();



		Long uniOpeId = null;
		try {
			uniOpeId = Long.parseLong(uniOpeIdStr);
		} catch (NumberFormatException e) {
			throw new IllegalArgumentException("ID de unidad operativa invalido: " + uniOpeIdStr);
		}

		Optional<InventarioLiquido> invOpt = inventarioRepo.findByFechaUniOpeIdAndEstadoCerrado(fecha, uniOpeId);

		if (invOpt.isPresent()) {
            throw new DuplicateEntityException("El inventario para esa fecha ya se encuentra cerrado para la uniOpeId" + uniOpeId);
		}

		List<Map<String, Object>> resultado = repository.ejecutarProcedure(request);
		return resultado.stream().map(DetalleProductoLiquidoMapper::fromMap).collect(Collectors.toList());
	}

	@Override
	@Transactional
	public void registrarInventarioCompleto(InventarioRequest request) {
		////Util.validarSesion();
		InventarioLiquido inventario = new InventarioLiquido();
		Date fechaInventario = parsearFecha(request.getFecha());

		Optional<InventarioLiquido> invliquido = validarInventarioNoExistente(fechaInventario,
				request.getUniOpeIdPadre());

		Date ahora = new Date();
		if (invliquido.isPresent()) {

			inventario = invliquido.orElse(new InventarioLiquido());

			actualizarInventario(inventario, ahora);
		} else {
			inventario = crearInventario(request, fechaInventario, ahora);
			inventarioRepo.save(inventario);

		}
		MyrstaInvntrioLqdoDetalle myrsta = crearMyrsta(request, inventario, ahora);
		myrstaRepo.saveAndFlush(myrsta);

		guardarDetalles(request, myrsta);

	}

	@Override
	@Transactional
	public void actualizarInventarioCompleto(InventarioRequest request) {
		//Util.validarSesion();
		Date fecha = parsearFecha(request.getFecha());
		Date ahora = new Date();

		// Buscar y actualizar inventario
		InventarioLiquido inventario = inventarioRepo
				.findByFechaInventarioAndUniOpeId(fecha, request.getUniOpeIdPadre())
				.orElseThrow(() -> new DataNotFoundException("Inventario no encontrado para fecha y uniOpeId"));

		actualizarInventario(inventario, ahora);

		// Buscar y actualizar MYRSTA
		MyrstaInvntrioLqdoDetalle myrsta = myrstaRepo
				.findByInventarioIdAndMyrstaId(inventario.getCdgo(), request.getUniOpeId())
				.orElseThrow(() -> new DataNotFoundException("MYRSTA no encontrado para inventario y uniOpePadre"));

		actualizarMyrsta(myrsta, ahora);

		// Actualizar detalles
		actualizarDetalles(request, myrsta);
	}

	private Date parsearFecha(String fechaStr) {
		try {
			return new SimpleDateFormat(FORMATO_FECHA).parse(fechaStr);
		} catch (ParseException e) {
			throw new IllegalArgumentException(ERROR_FORMATO_FECHA);
		}
	}

	private Optional<InventarioLiquido> validarInventarioNoExistente(Date fechaInventario, Long uniOpeIdPadre) {
		Optional<InventarioLiquido> existente = inventarioRepo.findByFechaInventarioAndUniOpeId(fechaInventario,
				uniOpeIdPadre);

		return existente;

	}

	private InventarioLiquido crearInventario(InventarioRequest request, Date fechaInventario, Date ahora) {
		return InventarioLiquido.builder().uniOpeId(request.getUniOpeIdPadre()).fechaInventario(fechaInventario)
				.estado(ESTADO_ACTIVO).usuarioCreador(USUARIO_SISTEMA).fechaCreacion(ahora).build();
	}

	private MyrstaInvntrioLqdoDetalle crearMyrsta(InventarioRequest request, InventarioLiquido inventario, Date ahora) {
		return MyrstaInvntrioLqdoDetalle.builder().inventarioId(inventario.getCdgo()).myrstaId(request.getUniOpeId())
				.usuarioCreador(USUARIO_SISTEMA).fechaCreacion(ahora).build();
	}

	private void guardarDetalles(InventarioRequest request, MyrstaInvntrioLqdoDetalle myrsta) {
		System.out.println("### Detalles recibidos:");
		request.getDetalles().forEach(det -> System.out
				.println("Producto: " + det.getProductoId() + ", existencia: " + det.getExistenciaObs()));
		List<DetalleInventarioLiquido> detalles = request.getDetalles().stream().map(det -> crearDetalle(det, myrsta))
				.collect(Collectors.toList());

		detalleRepo.saveAll(detalles);
	}

	private DetalleInventarioLiquido crearDetalle(InventarioRequest.DetalleRequest det,
			MyrstaInvntrioLqdoDetalle myrsta) {
		return DetalleInventarioLiquido.builder().myrstaInventarioId(myrsta.getCdgo()).productoId(det.getProductoId())
				.existencia(det.getExistenciaObs()).volumen(det.getVolumenObs())
				.existenciaCorregida(det.getExistenciaCor()).volumenCorregido(det.getVolumenCor()).build();
	}

	private void actualizarInventario(InventarioLiquido inventario, Date ahora) {
		inventario.setFechaModificacion(ahora);
		inventario.setUsuarioModificador(USUARIO_SISTEMA);
		inventarioRepo.save(inventario);
	}

	private void actualizarMyrsta(MyrstaInvntrioLqdoDetalle myrsta, Date ahora) {
		myrsta.setFechaModificacion(ahora);
		myrsta.setUsuarioModificador(USUARIO_SISTEMA);
		myrstaRepo.save(myrsta);
	}

	private void actualizarDetalles(InventarioRequest request, MyrstaInvntrioLqdoDetalle myrsta) {
		for (InventarioRequest.DetalleRequest det : request.getDetalles()) {
			DetalleInventarioLiquido detalle = detalleRepo
					.findByMyrstaInventarioIdAndProductoId(myrsta.getCdgo(), det.getProductoId())
					.orElseThrow(() -> new DataNotFoundException(
							"Detalle no encontrado para productoId: " + det.getProductoId()));

			actualizarDetalle(detalle, det);
			detalleRepo.save(detalle);
		}
	}

	private void actualizarDetalle(DetalleInventarioLiquido detalle, InventarioRequest.DetalleRequest det) {
		detalle.setExistencia(det.getExistenciaObs());
		detalle.setVolumen(det.getVolumenObs());
		detalle.setExistenciaCorregida(det.getExistenciaCor());
		detalle.setVolumenCorregido(det.getVolumenCor());
	}
}