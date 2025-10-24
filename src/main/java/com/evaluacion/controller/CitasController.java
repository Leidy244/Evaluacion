package com.evaluacion.controller;

import java.util.List;
import java.util.Optional;

import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

import com.evaluacion.model.Cita;
import com.evaluacion.model.Usuario;
import com.evaluacion.model.Profesional;
import com.evaluacion.model.Servicio;
import com.evaluacion.service.CitaService;
import com.evaluacion.service.UsuarioService;
import com.evaluacion.service.ProfesionalService;
import com.evaluacion.service.ServicioService;

import ch.qos.logback.classic.Logger;

@Controller
@RequestMapping("/citas")
public class CitasController {

	private final Logger LOGGER = (Logger) LoggerFactory.getLogger(CitasController.class);

	@Autowired
	private CitaService citaService;

	@Autowired
	private UsuarioService usuarioService;

	@Autowired
	private ProfesionalService profesionalService;

	@Autowired
	private ServicioService servicioService;

	@GetMapping
	public String index(Model model) {
		List<Cita> citas = citaService.listAll();
		model.addAttribute("citas", citas);
		model.addAttribute("mostrarFormulario", false);

		if (!model.containsAttribute("cita")) {
			model.addAttribute("cita", new Cita());
		}

		return "citas";
	}

	@GetMapping("/nuevo")
	public String nuevaCita(Model model) {
		List<Cita> citas = citaService.listAll();
		List<Usuario> usuarios = usuarioService.listAll();
		List<Profesional> profesionales = profesionalService.listAll();
		List<Servicio> servicios = servicioService.listAll();

		model.addAttribute("citas", citas);
		model.addAttribute("usuarios", usuarios);
		model.addAttribute("profesionales", profesionales);
		model.addAttribute("servicios", servicios);
		model.addAttribute("cita", new Cita());
		model.addAttribute("mostrarFormulario", true);

		return "citas";
	}

	@PostMapping("/guardar")
	public String guardarCita(@ModelAttribute Cita cita, @RequestParam("usuarioId") Integer usuarioId,
			@RequestParam("profesionalId") Integer profesionalId,
			@RequestParam(value = "servicioId", required = false) Integer servicioId, // Hacer opcional
			Model model) {

		System.out.println("=== DEBUG: Datos recibidos ===");
		System.out.println("Fecha: " + cita.getFecha());
		System.out.println("Estado: " + cita.getEstado());
		System.out.println("Usuario ID: " + usuarioId);
		System.out.println("Profesional ID: " + profesionalId);
		System.out.println("Servicio ID: " + servicioId);

		try {
			// Validación manual de campos
			if (cita.getFecha() == null) {
				model.addAttribute("error", "La fecha es obligatoria");
				return cargarFormularioConError(model);
			}

			if (cita.getEstado() == null || cita.getEstado().trim().isEmpty()) {
				model.addAttribute("error", "El estado es obligatorio");
				return cargarFormularioConError(model);
			}

			// Buscar y asignar usuario
			Optional<Usuario> usuarioOpt = usuarioService.getById(usuarioId);
			if (usuarioOpt.isEmpty()) {
				model.addAttribute("error", "Usuario no encontrado");
				return cargarFormularioConError(model);
			}
			cita.setUsuario(usuarioOpt.get());

			// Buscar y asignar profesional
			Optional<Profesional> profesionalOpt = profesionalService.getById(profesionalId);
			if (profesionalOpt.isEmpty()) {
				model.addAttribute("error", "Profesional no encontrado");
				return cargarFormularioConError(model);
			}
			cita.setProfesional(profesionalOpt.get());

			// Buscar y asignar servicio (OPCIONAL)
			if (servicioId != null) {
				Optional<Servicio> servicioOpt = servicioService.getById(servicioId);
				if (servicioOpt.isPresent()) {
					cita.setServicio(servicioOpt.get());
				}
			}
			// Si servicioId es null, la cita se guarda sin servicio

			System.out.println("=== OBJETO A GUARDAR ===");
			System.out.println("Fecha: " + cita.getFecha());
			System.out.println("Estado: " + cita.getEstado());
			System.out.println("Usuario: " + cita.getUsuario().getNombre());
			System.out.println("Profesional: " + cita.getProfesional().getEspecialidad());
			System.out.println(
					"Servicio: " + (cita.getServicio() != null ? cita.getServicio().getNombre() : "Sin servicio"));

			Cita citaGuardada = citaService.save(cita);
			System.out.println("✅ Cita guardada con ID: " + citaGuardada.getId());

		} catch (Exception e) {
			System.out.println("❌ Error completo al guardar:");
			e.printStackTrace();
			model.addAttribute("error", "Error al guardar: " + e.getMessage());
			return cargarFormularioConError(model);
		}

		return "redirect:/citas";
	}

	@GetMapping("/editar/{id}")
	public String editarCita(@PathVariable Integer id, Model model) {
		Optional<Cita> citaOpt = citaService.getById(id);
		List<Cita> citas = citaService.listAll();
		List<Usuario> usuarios = usuarioService.listAll();
		List<Profesional> profesionales = profesionalService.listAll();
		List<Servicio> servicios = servicioService.listAll();

		model.addAttribute("citas", citas);
		model.addAttribute("usuarios", usuarios);
		model.addAttribute("profesionales", profesionales);
		model.addAttribute("servicios", servicios);
		model.addAttribute("mostrarFormulario", true);

		if (citaOpt.isPresent()) {
			model.addAttribute("cita", citaOpt.get());
		} else {
			model.addAttribute("cita", new Cita());
			model.addAttribute("error", "Cita no encontrada");
		}

		return "citas";
	}

	@GetMapping("/eliminar/{id}")
	public String eliminarCita(@PathVariable Integer id) {
		citaService.delete(id);
		return "redirect:/citas";
	}

	private String cargarFormularioConError(Model model) {
		List<Cita> citas = citaService.listAll();
		List<Usuario> usuarios = usuarioService.listAll();
		List<Profesional> profesionales = profesionalService.listAll();
		List<Servicio> servicios = servicioService.listAll();

		model.addAttribute("citas", citas);
		model.addAttribute("usuarios", usuarios);
		model.addAttribute("profesionales", profesionales);
		model.addAttribute("servicios", servicios);
		model.addAttribute("mostrarFormulario", true);
		return "citas";
	}
}