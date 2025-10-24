package com.evaluacion.controller;

import java.util.List;
import java.util.Optional;

import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.*;

import com.evaluacion.model.Usuario;
import com.evaluacion.service.UsuarioService;

import ch.qos.logback.classic.Logger;

@Controller
@RequestMapping("/usuarios")
public class UsuarioController {

	private final Logger LOGGER = (Logger) LoggerFactory.getLogger(UsuarioController.class);

	@Autowired
	private UsuarioService usuarioService;

	@GetMapping
	public String index(Model model) {
		List<Usuario> usuarios = usuarioService.listAll();
		model.addAttribute("usuarios", usuarios);

		// Por defecto no mostrar formulario
		if (!model.containsAttribute("mostrarFormulario")) {
			model.addAttribute("mostrarFormulario", false);
		}

		// Siempre asegurar que hay un objeto usuario
		if (!model.containsAttribute("usuario")) {
			model.addAttribute("usuario", new Usuario());
		}

		return "index";
	}

	// Mostrar formulario para nuevo usuario
	@GetMapping("/nuevo")
	public String nuevoUsuario(Model model) {
		List<Usuario> usuarios = usuarioService.listAll();
		model.addAttribute("usuarios", usuarios);
		model.addAttribute("usuario", new Usuario());
		model.addAttribute("mostrarFormulario", true);

		return "index";
	}

	// Guardar usuario
	@PostMapping("/guardar")
	public String guardarUsuario(@ModelAttribute("usuario") Usuario usuario, 
			BindingResult result, 
	                           Model model) {
	    
	    if (result.hasErrors()) {
	        // Si hay errores de validación, volver a mostrar el formulario
	        List<Usuario> usuarios = usuarioService.listAll();
	        model.addAttribute("usuarios", usuarios);
	        model.addAttribute("mostrarFormulario", true);
	        model.addAttribute("error", "Error en los datos del formulario");
	        return "index";
	    }
	    
	    try {
	        usuarioService.save(usuario);
	    } catch (Exception e) {
	        // Manejar error al guardar
	        List<Usuario> usuarios = usuarioService.listAll();
	        model.addAttribute("usuarios", usuarios);
	        model.addAttribute("mostrarFormulario", true);
	        model.addAttribute("error", "Error al guardar el usuario: " + e.getMessage());
	        return "index";
	    }
	    
	    return "redirect:/usuarios";
	}

	// Editar usuario
	@GetMapping("/editar/{id}")
	public String editarUsuario(@PathVariable Integer id, Model model) {
		Optional<Usuario> usuarioOpt = usuarioService.getById(id);
		List<Usuario> usuarios = usuarioService.listAll();

		model.addAttribute("usuarios", usuarios);
		model.addAttribute("mostrarFormulario", true);

		if (usuarioOpt.isPresent()) {
			model.addAttribute("usuario", usuarioOpt.get());
		} else {
			model.addAttribute("usuario", new Usuario());
		}

		return "index";
	}

	// Eliminar usuario
	@GetMapping("/eliminar/{id}")
	public String eliminarUsuario(@PathVariable Integer id) {
		usuarioService.delete(id);
		return "redirect:/usuarios";
	}
}
