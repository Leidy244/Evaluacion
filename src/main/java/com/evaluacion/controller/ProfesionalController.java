package com.evaluacion.controller;

import java.util.List;
import java.util.Optional;

import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

import com.evaluacion.model.Profesional;
import com.evaluacion.service.ProfesionalService;

import ch.qos.logback.classic.Logger;

@Controller
@RequestMapping("/profesionales")
public class ProfesionalController {

	private final Logger LOGGER = (Logger) LoggerFactory.getLogger(ProfesionalController.class);

	@Autowired
	private ProfesionalService profesionalService;

	@GetMapping
	public String index(Model model) {
		List<Profesional> profesionales = profesionalService.listAll();
		model.addAttribute("profesionales", profesionales);
		model.addAttribute("mostrarFormulario", false);

		if (!model.containsAttribute("profesional")) {
			model.addAttribute("profesional", new Profesional());
		}

		return "profesionales";
	}

	@GetMapping("/nuevo")
	public String nuevoProfesional(Model model) {
		List<Profesional> profesionales = profesionalService.listAll();
		model.addAttribute("profesionales", profesionales);
		model.addAttribute("profesional", new Profesional());
		model.addAttribute("mostrarFormulario", true);

		return "profesionales";
	}

	@PostMapping("/guardar")
	public String guardarProfesional(@ModelAttribute Profesional profesional, Model model) {

		System.out.println("=== DEBUG: Datos recibidos ===");
		System.out.println("Profesional object: " + profesional);
		System.out.println("Especialidad: " + profesional.getEspecialidad());
		System.out.println("Disponibilidad: " + profesional.getDisponibilidad());
		System.out.println("ID: " + profesional.getId());

		// Validar que el objeto no sea null
		if (profesional == null) {
			System.out.println("❌ ERROR: El objeto profesional es NULL");
			model.addAttribute("error", "El objeto profesional es nulo");
			return cargarFormularioConError(model);
		}

		try {
			// Validación manual de campos
			if (profesional.getEspecialidad() == null || profesional.getEspecialidad().trim().isEmpty()) {
				model.addAttribute("error", "La especialidad es obligatoria");
				return cargarFormularioConError(model);
			}

			if (profesional.getDisponibilidad() == null) {
				model.addAttribute("error", "La disponibilidad es obligatoria");
				return cargarFormularioConError(model);
			}

			// DEBUG: Verificar el estado del objeto antes de guardar
			System.out.println("=== ANTES DE GUARDAR ===");
			System.out.println("Especialidad: " + profesional.getEspecialidad());
			System.out.println("Disponibilidad: " + profesional.getDisponibilidad());
			System.out.println("Usuario: " + profesional.getUsuario());
			System.out.println("Citas: " + profesional.getCitas());

			// Guardar directamente sin modificar relaciones
			Profesional profesionalGuardado = profesionalService.save(profesional);
			System.out.println("✅ Profesional guardado con ID: " + profesionalGuardado.getId());

		} catch (Exception e) {
			System.out.println("❌ Error completo al guardar:");
			e.printStackTrace();
			model.addAttribute("error", "Error al guardar: " + e.getMessage());
			return cargarFormularioConError(model);
		}

		return "redirect:/profesionales";
	}

	@GetMapping("/editar/{id}")
	public String editarProfesional(@PathVariable Integer id, Model model) {
		Optional<Profesional> profesionalOpt = profesionalService.getById(id);
		List<Profesional> profesionales = profesionalService.listAll();

		model.addAttribute("profesionales", profesionales);
		model.addAttribute("mostrarFormulario", true);

		if (profesionalOpt.isPresent()) {
			model.addAttribute("profesional", profesionalOpt.get());
		} else {
			model.addAttribute("profesional", new Profesional());
			model.addAttribute("error", "Profesional no encontrado");
		}

		return "profesionales";
	}

	@GetMapping("/eliminar/{id}")
	public String eliminarProfesional(@PathVariable Integer id) {
		profesionalService.delete(id);
		return "redirect:/profesionales";
	}

	private String cargarFormularioConError(Model model) {
		List<Profesional> profesionales = profesionalService.listAll();
		model.addAttribute("profesionales", profesionales);
		model.addAttribute("mostrarFormulario", true);
		return "profesionales";
	}
}