package gob.osinergmin.scop3.inventarios.job;

import gob.osinergmin.scop3.inventarios.dto.SfhFsclzdresDTO;
import gob.osinergmin.scop3.inventarios.dto.SfhUnddesOprtvasDTO;
import gob.osinergmin.scop3.inventarios.job.util.EnviarMail;
import gob.osinergmin.scop3.inventarios.job.util.FechasFaltantesPorAgente;
import gob.osinergmin.scop3.inventarios.model.AgenteOpeAlm;
import gob.osinergmin.scop3.inventarios.model.ScopInntrioLiquiXAgenteView;
import gob.osinergmin.scop3.inventarios.repository.AgenteOpeAlmRepository;
import gob.osinergmin.scop3.inventarios.repository.ScopInntrioLiquiXAgenteRepository;
import gob.osinergmin.scop3.inventarios.service.SfhFsclzdresService;
import gob.osinergmin.scop3.inventarios.service.SfhUnddesOprtvasService;
import gob.osinergmin.scop3.inventarios.util.Constantes;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.scheduling.annotation.Scheduled;
import org.springframework.stereotype.Component;

import java.time.*;
import java.time.format.*;
import java.util.ArrayList;
import java.util.stream.Collectors;
import java.util.*;

@Component
public class envioCorreo {

	@Value("${rhows.url}")
	private String url;

	@Value("${rhows.token}")
	private String token;

	@Autowired
	private EnviarMail enviarMail;

	@Autowired
	private ScopInntrioLiquiXAgenteRepository inventarioRepo;

	@Autowired
	private AgenteOpeAlmRepository agenteRepo;

	@Autowired
	private SfhUnddesOprtvasService sghUniddesOperativaService;

	@Autowired
	private SfhFsclzdresService sfhFsclzdresService;

	@Scheduled(cron = "${enviar.alerta.cron}", zone = "America/Lima")
	public void ejecutarAlerta() {
		Map<Long, List<FechasFaltantesPorAgente>> agrupadoPorPadre = new HashMap<>();

		// enviar correo a agentes por fechas pendientes a registrar

		List<AgenteOpeAlm> agentes = agenteRepo.findByEstadoAndUniOpePadreIdIsNotNull(Constantes.ESTADO_ACTIVO);

		for (AgenteOpeAlm uni : agentes) {
			Long padreId = uni.getUniOpePadreId();
			Long hijoId = uni.getUniOpeId();
			List<LocalDate> fechasFaltantes = obtenerFechasFaltantesInventario(uni.getUniOpeId());
			System.out.println(fechasFaltantes);

			agrupadoPorPadre.computeIfAbsent(padreId, k -> new ArrayList<>())
					.add(new FechasFaltantesPorAgente(hijoId, fechasFaltantes));
		}

		enviarCorreoAgentes(agrupadoPorPadre);
		enviarCorreoFiscalizadores(agrupadoPorPadre);
		// enviar correo a agentes por no haber presentado fechas
		String fechaHoy = LocalDate.now().format(DateTimeFormatter.ofPattern("dd-MM-yyyy"));

		List<ScopInntrioLiquiXAgenteView> inventarioxAgente = inventarioRepo.findInventariobyEstado(fechaHoy);

		Map<Long, List<FechasFaltantesPorAgente>> resultado = obtenerFechasNoPresentadas(inventarioxAgente);
		enviarCorreoAgentesNoPresentada(resultado);
		enviarCorreoFiscalizadoresPresentada(resultado);


	}

	public void enviarCorreoAgentes(Map<Long, List<FechasFaltantesPorAgente>> agrupadoPorPadre) {
		DateTimeFormatter formatter = DateTimeFormatter.ofPattern("dd/MM/yyyy");

		for (Map.Entry<Long, List<FechasFaltantesPorAgente>> entry : agrupadoPorPadre.entrySet()) {
			Long padreId = entry.getKey();
			List<FechasFaltantesPorAgente> hijos = entry.getValue();

			SfhUnddesOprtvasDTO unidadOperativa = sghUniddesOperativaService.buscarPorUniOpeId(padreId);
			if (unidadOperativa != null && unidadOperativa.getEmail() != null) {
				String correoDestino = unidadOperativa.getEmail();

				// Unificar todas las fechas de los hijos
				List<LocalDate> fechasUnificadas = hijos.stream().flatMap(h -> h.getFechasFaltantes().stream())
						.distinct().sorted().collect(Collectors.toList());

				StringBuilder html = new StringBuilder();
				html.append("<p>Estimado,</p>");
				html.append("<p>Está pendiente el registro de inventario de CL en las siguientes fechas:</p>");

				html.append(
						"<table border='1' cellpadding='6' cellspacing='0' style='border-collapse:collapse; font-family:Arial; font-size:14px;'>");
				html.append("<thead><tr style='background-color:#f2f2f2;'>")
						.append("<th>Unidad Operativa Padre ID</th>").append("<th>Fechas No Registradas</th>")
						.append("</tr></thead>");
				html.append("<tbody><tr><td>").append(padreId).append("</td><td>");

				if (fechasUnificadas.isEmpty()) {
					html.append("Ninguna");
				} else {
					html.append(
							fechasUnificadas.stream().map(f -> f.format(formatter)).collect(Collectors.joining(", ")));
				}

				html.append("</td></tr></tbody></table>");

				enviarMail.setUrl(url);
				enviarMail.setToken(token);
				enviarMail.setAsunto("Registro de Inventario Diario No Realizado");
				enviarMail.setMensaje(html.toString());
				enviarMail.setCorreos(Arrays.asList(correoDestino));

				enviarMail.send();

				System.out.println("Correo enviado al padre " + padreId + " -> " + correoDestino);
			} else {
				System.err.println("No se encontro correo para padre con ID: " + padreId);
			}
		}
	}

	public void enviarCorreoFiscalizadores(Map<Long, List<FechasFaltantesPorAgente>> agrupadoPorPadre) {
		DateTimeFormatter formatter = DateTimeFormatter.ofPattern("dd/MM/yyyy");

		for (Map.Entry<Long, List<FechasFaltantesPorAgente>> entry : agrupadoPorPadre.entrySet()) {
			Long padreId = entry.getKey();
			List<FechasFaltantesPorAgente> hijos = entry.getValue();

			List<SfhFsclzdresDTO> fiscalizadores = sfhFsclzdresService.buscarPorUnidad(Constantes.CODIGO_UNIDAD_USPR);

			if (fiscalizadores != null && !fiscalizadores.isEmpty()) {
				for (SfhFsclzdresDTO fiscalizador : fiscalizadores) {
					if (fiscalizador.getEmail() != null) {
						String correoDestino = fiscalizador.getEmail();

						// Unificar fechas de los hijos
						List<LocalDate> fechasUnificadas = hijos.stream().flatMap(h -> h.getFechasFaltantes().stream())
								.distinct().sorted().collect(Collectors.toList());

						// Armar correo HTML
						StringBuilder html = new StringBuilder();
						html.append("<p>Estimado Fiscalizador,</p>");
						html.append(
								"<p>Se hace de conocimiento que esta pendiente el registro de inventario de los siguientes agentes fiscalizados:</p>");

						html.append(
								"<table border='1' cellpadding='6' cellspacing='0' style='border-collapse:collapse; font-family:Arial; font-size:14px;'>");
						html.append("<thead><tr style='background-color:#f2f2f2;'>")
								.append("<th>Unidad Operativa Padre ID</th>").append("<th>Fechas No Registradas</th>")
								.append("</tr></thead>");
						html.append("<tbody><tr><td>").append(padreId).append("</td><td>");

						if (fechasUnificadas.isEmpty()) {
							html.append("Ninguna");
						} else {
							html.append(fechasUnificadas.stream().map(f -> f.format(formatter))
									.collect(Collectors.joining(", ")));
						}

						html.append("</td></tr></tbody></table>");
						html.append("<br/>");
						html.append("<p><b>Módulo de Inventario Diario</b><br/>");
						html.append("Plataforma Virtual de Osinergmin - PVO</p>");
						// Configurar envio de correo
						enviarMail.setUrl(url);
						enviarMail.setToken(token);
						enviarMail.setAsunto("Registro de Inventario Diario Pendiente");
						enviarMail.setMensaje(html.toString());
						enviarMail.setCorreos(Arrays.asList(correoDestino));

						enviarMail.send();

						System.out.println(
								"Correo enviado a Fiscalizador (" + fiscalizador.getCodigo() + ") -> " + correoDestino);
					} else {
						System.err.println("Fiscalizador sin correo válido: " + fiscalizador.getCodigo());
					}
				}
			} else {
				System.err.println("No se encontraron Fiscalizadores para código");
			}
		}
	}

	public void enviarCorreoAgentesNoPresentada(Map<Long, List<FechasFaltantesPorAgente>> agrupadoPorPadre) {
		DateTimeFormatter formatter = DateTimeFormatter.ofPattern("dd/MM/yyyy");

		for (Map.Entry<Long, List<FechasFaltantesPorAgente>> entry : agrupadoPorPadre.entrySet()) {
			Long padreId = entry.getKey();
			List<FechasFaltantesPorAgente> hijos = entry.getValue();

			SfhUnddesOprtvasDTO unidadOperativa = sghUniddesOperativaService.buscarPorUniOpeId(padreId);
			if (unidadOperativa != null && unidadOperativa.getEmail() != null) {
				String correoDestino = unidadOperativa.getEmail();

				// Unificar todas las fechas no presentadas de los hijos
				List<LocalDate> fechasNoPresentadas = hijos.stream().flatMap(h -> h.getFechasFaltantes().stream())
						.distinct().sorted().collect(Collectors.toList());

				StringBuilder html = new StringBuilder();
				html.append("<p>Estimado,</p>");
				html.append("<p>Está pendiente la presentacion de inventario en las siguientes fechas:</p>");

				html.append(
						"<table border='1' cellpadding='6' cellspacing='0' style='border-collapse:collapse; font-family:Arial; font-size:14px;'>");
				html.append("<thead><tr style='background-color:#f2f2f2;'>")
						.append("<th>Unidad Operativa Padre ID</th>").append("<th>Fechas No Presentadas</th>")
						.append("</tr></thead>");
				html.append("<tbody><tr><td>").append(padreId).append("</td><td>");

				if (fechasNoPresentadas.isEmpty()) {
					html.append("Ninguna");
				} else {
					html.append(fechasNoPresentadas.stream().map(f -> f.format(formatter))
							.collect(Collectors.joining(", ")));
				}

				html.append("</td></tr></tbody></table>");

				enviarMail.setUrl(url);
				enviarMail.setToken(token);
				enviarMail.setAsunto("Registro de Inventario Diario No Presentado");
				enviarMail.setMensaje(html.toString());
				enviarMail.setCorreos(Arrays.asList(correoDestino));

				enviarMail.send();

				System.out.println("Correo enviado al padre " + padreId + " -> " + correoDestino);
			} else {
				System.err.println("No se encontro correo para padre con ID: " + padreId);
			}
		}
	}

	public void enviarCorreoFiscalizadoresPresentada(Map<Long, List<FechasFaltantesPorAgente>> agrupadoPorPadre) {
		DateTimeFormatter formatter = DateTimeFormatter.ofPattern("dd/MM/yyyy");

		for (Map.Entry<Long, List<FechasFaltantesPorAgente>> entry : agrupadoPorPadre.entrySet()) {
			Long padreId = entry.getKey();
			List<FechasFaltantesPorAgente> hijos = entry.getValue();

			List<SfhFsclzdresDTO> fiscalizadores = sfhFsclzdresService.buscarPorUnidad(111L);

			if (fiscalizadores != null && !fiscalizadores.isEmpty()) {
				for (SfhFsclzdresDTO fiscalizador : fiscalizadores) {
					if (fiscalizador.getEmail() != null) {
						String correoDestino = fiscalizador.getEmail();
						List<LocalDate> fechasNoPresentadas = hijos.stream()
								.flatMap(h -> h.getFechasFaltantes().stream()).distinct().sorted()
								.collect(Collectors.toList());

						StringBuilder html = new StringBuilder();
						html.append("<p>Estimado,</p>");

						if (fechasNoPresentadas.isEmpty()) {
							html.append("<p>La unidad operativa con ID <b>").append(padreId).append(
									"<p>Se hace de conocimiento que se ha realizado el reporte de existencias al 100%.</p>")
									.append("<br/>").append("<p><b>Módulo de Inventario Diario</b><br/>")
									.append("Plataforma Virtual de Osinergmin - PVO</p>");
						}

						enviarMail.setUrl(url);
						enviarMail.setToken(token);
						enviarMail.setAsunto("Registro de Inventario Diario No Presentado");
						enviarMail.setMensaje(html.toString());
						enviarMail.setCorreos(Arrays.asList(correoDestino));

						enviarMail.send();

						System.out.println("Correo enviado al padre " + padreId + " -> " + correoDestino);
					} else {
						System.err.println("No se encontro correo para padre con ID: " + padreId);
					}
				}
			}
		}
	}

	public List<LocalDate> obtenerFechasFaltantesInventario(Long uniopeId) {
		// Buscar agente
		AgenteOpeAlm agente = agenteRepo.findByUniOpeId(uniopeId)
				.orElseThrow(() -> new RuntimeException("Agente no encontrado"));

		LocalDate fechaInicio = agente.getFechaCreacion().toInstant().atZone(ZoneId.systemDefault()).toLocalDate();
		LocalDate fechaFin = LocalDate.now();

		// Fechas registradas en la vista
		List<Date> fechasInventario = inventarioRepo.findFechasInventarioByUniopeId(uniopeId);

		Set<LocalDate> fechasRegistradas = fechasInventario.stream()
				.map(f -> f.toInstant().atZone(ZoneId.systemDefault()).toLocalDate()).collect(Collectors.toSet());

		// Generar fechas entre inicio y hoy
		List<LocalDate> fechasFaltantes = new ArrayList<>();
		for (LocalDate fecha = fechaInicio; !fecha.isAfter(fechaFin); fecha = fecha.plusDays(1)) {
			if (!fechasRegistradas.contains(fecha)) {
				fechasFaltantes.add(fecha);
			}
		}

		return fechasFaltantes;
	}

	public Map<Long, List<FechasFaltantesPorAgente>> obtenerFechasNoPresentadas(
			List<ScopInntrioLiquiXAgenteView> inventarioxAgente) {
		Map<Long, List<FechasFaltantesPorAgente>> resultadoFinal = new HashMap<>();

		Map<Long, Map<Long, List<LocalDate>>> agrupado = inventarioxAgente.stream()
				.filter(v -> v.getUniopePadreId() != null && v.getFechaInventario() != null)
				.collect(Collectors.groupingBy(ScopInntrioLiquiXAgenteView::getUniopePadreId,
						Collectors.groupingBy(ScopInntrioLiquiXAgenteView::getUniopeId, Collectors.mapping(
								v -> v.getFechaInventario().toInstant().atZone(ZoneId.systemDefault()).toLocalDate(),
								Collectors.toList()))));

		for (Map.Entry<Long, Map<Long, List<LocalDate>>> padreEntry : agrupado.entrySet()) {
			Long padreId = padreEntry.getKey();
			Map<Long, List<LocalDate>> hijos = padreEntry.getValue();

			List<FechasFaltantesPorAgente> lista = hijos.entrySet().stream()
					.map(e -> new FechasFaltantesPorAgente(e.getKey(), e.getValue())).collect(Collectors.toList());

			resultadoFinal.put(padreId, lista);
		}

		return resultadoFinal;

	}

}
