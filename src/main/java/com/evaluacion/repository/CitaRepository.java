package com.evaluacion.repository;

import java.util.Date;
import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.evaluacion.model.Cita;

@Repository
public interface CitaRepository extends JpaRepository<Cita, Integer>{
	
	 // Buscar citas por usuario
		List<Cita> findByUsuarioId(Integer usuarioId);

    // Buscar citas por profesional
    List<Cita> findByProfesionalId(Integer profesionalId);

    // Buscar citas por servicio
    List<Cita> findByServicioId(Integer servicioId);

    // Buscar citas por fecha
    List<Cita> findByFecha(Date fecha);

}
