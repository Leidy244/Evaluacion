package com.evaluacion.controller;

import java.util.List;
import java.util.Optional;

import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.*;

import com.evaluacion.model.Cita;
import com.evaluacion.service.CitaService;

import ch.qos.logback.classic.Logger;

@Controller
@RequestMapping("/citas")
public class CitasController {

	private final Logger LOGGER = (Logger) LoggerFactory.getLogger(CitasController.class);

	@Autowired
	private CitaService citaService;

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

	// Mostrar formulario para nueva cita
	@GetMapping("/nuevo")
	public String nuevaCita(Model model) {
		List<Cita> citas = citaService.listAll();
		model.addAttribute("citas", citas);
		model.addAttribute("cita", new Cita());
		model.addAttribute("mostrarFormulario", true);

		return "citas";
	}

	// Guardar cita
	@PostMapping("/guardar")
	public String guardarCita(@ModelAttribute("cita") Cita cita, BindingResult result, Model model) {

		if (result.hasErrors()) {
			List<Cita> citas = citaService.listAll();
			model.addAttribute("citas", citas);
			model.addAttribute("mostrarFormulario", true);
			model.addAttribute("error", "Error en los datos del formulario");
			return "citas";
		}

		try {
			citaService.save(cita);
		} catch (Exception e) {
			List<Cita> citas = citaService.listAll();
			model.addAttribute("citas", citas);
			model.addAttribute("mostrarFormulario", true);
			model.addAttribute("error", "Error al guardar la cita: " + e.getMessage());
			return "citas";
		}

		return "redirect:/citas";
	}

	// Editar cita
	@GetMapping("/editar/{id}")
	public String editarCita(@PathVariable Integer id, Model model) {
		Optional<Cita> citaOpt = citaService.getById(id);
		List<Cita> citas = citaService.listAll();

		model.addAttribute("citas", citas);
		model.addAttribute("mostrarFormulario", true);

		if (citaOpt.isPresent()) {
			model.addAttribute("cita", citaOpt.get());
		} else {
			model.addAttribute("cita", new Cita());
			model.addAttribute("error", "Cita no encontrada");
		}

		return "citas";
	}

	// Eliminar cita
	@GetMapping("/eliminar/{id}")
	public String eliminarCita(@PathVariable Integer id) {
		citaService.delete(id);
		return "redirect:/citas";
	}
}