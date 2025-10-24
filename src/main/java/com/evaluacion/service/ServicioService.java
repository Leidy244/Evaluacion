package com.evaluacion.service;

import java.util.List;
import java.util.Optional;

import com.evaluacion.model.Servicio;

public interface ServicioService {

	List<Servicio> listAll(); // listar

	Optional<Servicio> getById(Integer id); // buscar

	Servicio save(Servicio servicio); // guardar

	void delete(Integer id);// eliminar
}
