package com.evaluacion.service;

import java.util.Date;
import java.util.List;
import java.util.Optional;

import com.evaluacion.model.Cita;

public interface CitaService {

	List<Cita> listAll(); // Listar todas las citas

	Optional<Cita> getById(Integer id); // Buscar cita por id

	Cita save(Cita cita); // Crear o actualizar cita

	void delete(Integer id); // Eliminar cita por id

	// Métodos opcionales
	List<Cita> findByUsuarioId(Integer usuarioId);

	List<Cita> findByProfesionalId(Integer profesionalId);

	List<Cita> findByServicioId(Integer servicioId);

	List<Cita> findByFecha(Date fecha);

	List<Cita> findAllById(List<Integer> citasIds);
}
