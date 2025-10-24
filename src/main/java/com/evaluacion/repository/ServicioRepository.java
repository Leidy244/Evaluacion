package com.evaluacion.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.evaluacion.model.Servicio;

@Repository
public interface ServicioRepository extends JpaRepository<Servicio, Integer> {

	// Buscar servicios por nombre
	Servicio findByNombre(String nombre);

}
