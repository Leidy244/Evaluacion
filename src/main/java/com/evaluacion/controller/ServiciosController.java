package com.evaluacion.controller;

import java.util.List;
import java.util.Optional;

import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

import com.evaluacion.model.Servicio;
import com.evaluacion.service.ServicioService;

import ch.qos.logback.classic.Logger;

@Controller
@RequestMapping("/servicios")
public class ServiciosController {

	private final Logger LOGGER = (Logger) LoggerFactory.getLogger(ServiciosController.class);

	@Autowired
	private ServicioService servicioService;

	@GetMapping
	public String index(Model model) {
		List<Servicio> servicios = servicioService.listAll();
		model.addAttribute("servicios", servicios);
		model.addAttribute("mostrarFormulario", false);

		if (!model.containsAttribute("servicio")) {
			model.addAttribute("servicio", new Servicio());
		}

		return "servicios";
	}

	@GetMapping("/nuevo")
	public String nuevoServicio(Model model) {
		List<Servicio> servicios = servicioService.listAll();
		model.addAttribute("servicios", servicios);
		model.addAttribute("servicio", new Servicio());
		model.addAttribute("mostrarFormulario", true);
		model.addAttribute("esEdicion", false); // Indicar que es nuevo

		return "servicios";
	}

	// MÉTODO PARA CREAR NUEVO SERVICIO
	@PostMapping("/guardar")
	public String guardarServicio(@RequestParam String nombre, @RequestParam(required = false) String descripcion,
			@RequestParam(required = false) String duracion, @RequestParam Double precio, Model model) {

		System.out.println("=== CREANDO NUEVO SERVICIO ===");
		System.out.println("Nombre: " + nombre);
		System.out.println("Descripción: " + descripcion);
		System.out.println("Duración: " + duracion);
		System.out.println("Precio: " + precio);

		try {
			// Validación manual de campos
			if (nombre == null || nombre.trim().isEmpty()) {
				model.addAttribute("error", "El nombre es obligatorio");
				return cargarFormularioConError(model, false);
			}

			if (precio == null || precio <= 0) {
				model.addAttribute("error", "El precio debe ser mayor a 0");
				return cargarFormularioConError(model, false);
			}

			// Crear nuevo objeto Servicio manualmente
			Servicio servicio = new Servicio();
			servicio.setNombre(nombre);
			servicio.setDescripcion(descripcion);
			servicio.setDuracion(duracion);
			servicio.setPrecio(precio);
			// Las citas se mantienen como null por defecto

			System.out.println("Objeto creado: " + servicio);

			Servicio servicioGuardado = servicioService.save(servicio);
			System.out.println("✅ NUEVO Servicio guardado con ID: " + servicioGuardado.getId());

		} catch (Exception e) {
			System.out.println("❌ Error creando servicio: " + e.getMessage());
			e.printStackTrace();
			model.addAttribute("error", "Error al guardar: " + e.getMessage());
			return cargarFormularioConError(model, false);
		}

		return "redirect:/servicios";
	}

	// MÉTODO PARA ACTUALIZAR SERVICIO EXISTENTE
	@PostMapping("/actualizar")
	public String actualizarServicio(@ModelAttribute Servicio servicio, Model model) {

		System.out.println("=== ACTUALIZANDO SERVICIO ===");
		System.out.println("Servicio a actualizar: " + servicio);
		System.out.println("ID: " + servicio.getId());
		System.out.println("Nombre: " + servicio.getNombre());

		if (servicio == null || servicio.getId() == null) {
			model.addAttribute("error", "No se puede actualizar un servicio sin ID");
			return cargarFormularioConError(model, true);
		}

		try {
			// Validación
			if (servicio.getNombre() == null || servicio.getNombre().trim().isEmpty()) {
				model.addAttribute("error", "El nombre es obligatorio");
				return cargarFormularioConError(model, true);
			}

			if (servicio.getPrecio() == null || servicio.getPrecio() <= 0) {
				model.addAttribute("error", "El precio debe ser mayor a 0");
				return cargarFormularioConError(model, true);
			}

			// Obtener el servicio existente para preservar las relaciones
			Optional<Servicio> servicioExistenteOpt = servicioService.getById(servicio.getId());
			if (servicioExistenteOpt.isPresent()) {
				Servicio servicioExistente = servicioExistenteOpt.get();

				// Actualizar solo los campos básicos, mantener las relaciones
				servicioExistente.setNombre(servicio.getNombre());
				servicioExistente.setDescripcion(servicio.getDescripcion());
				servicioExistente.setDuracion(servicio.getDuracion());
				servicioExistente.setPrecio(servicio.getPrecio());
				// Mantener las citas existentes

				Servicio servicioActualizado = servicioService.save(servicioExistente);
				System.out.println("✅ Servicio ACTUALIZADO con ID: " + servicioActualizado.getId());
			} else {
				model.addAttribute("error", "Servicio no encontrado para actualizar");
				return cargarFormularioConError(model, true);
			}

		} catch (Exception e) {
			System.out.println("❌ Error actualizando servicio: " + e.getMessage());
			e.printStackTrace();
			model.addAttribute("error", "Error al actualizar: " + e.getMessage());
			return cargarFormularioConError(model, true);
		}

		return "redirect:/servicios";
	}

	@GetMapping("/editar/{id}")
	public String editarServicio(@PathVariable Integer id, Model model) {
		Optional<Servicio> servicioOpt = servicioService.getById(id);
		List<Servicio> servicios = servicioService.listAll();

		model.addAttribute("servicios", servicios);
		model.addAttribute("mostrarFormulario", true);
		model.addAttribute("esEdicion", true); // Indicar que es edición

		if (servicioOpt.isPresent()) {
			model.addAttribute("servicio", servicioOpt.get());
		} else {
			model.addAttribute("servicio", new Servicio());
			model.addAttribute("error", "Servicio no encontrado");
		}

		return "servicios";
	}

	@GetMapping("/eliminar/{id}")
	public String eliminarServicio(@PathVariable Integer id) {
		servicioService.delete(id);
		return "redirect:/servicios";
	}

	private String cargarFormularioConError(Model model, boolean esEdicion) {
		List<Servicio> servicios = servicioService.listAll();
		model.addAttribute("servicios", servicios);
		model.addAttribute("mostrarFormulario", true);
		model.addAttribute("esEdicion", esEdicion);
		return "servicios";
	}
}