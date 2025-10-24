package com.evaluacion.service;

import java.util.List;
import java.util.Optional;

import com.evaluacion.model.Profesional;

public interface ProfesionalService {

	List<Profesional> listAll(); // Listar todos los profesionales

	Optional<Profesional> getById(Integer id); // Buscar por id

	Profesional save(Profesional profesional); // Crear o actualizar

	void delete(Integer id); // Eliminar pr id
}
