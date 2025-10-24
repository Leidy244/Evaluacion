package com.evaluacion.service;

import java.util.Date;
import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.evaluacion.model.Cita;
import com.evaluacion.repository.CitaRepository;

@Service
public class CitaServiceImplement implements CitaService {

	@Autowired
	private CitaRepository citaRepository;

	@Override
	public List<Cita> listAll() {
		return citaRepository.findAll();
	}

	@Override
	public Optional<Cita> getById(Integer id) {
		return citaRepository.findById(id);
	}

	@Override
	public Cita save(Cita cita) {
		return citaRepository.save(null);
	}

	@Override
	public void delete(Integer id) {
		citaRepository.deleteById(id);
	}

	@Override
	public List<Cita> findByUsuarioId(Integer usuarioId) {
		// TODO Auto-generated method stub
		return null;
	}

	@Override
	public List<Cita> findByProfesionalId(Integer profesionalId) {
		// TODO Auto-generated method stub
		return null;
	}

	@Override
	public List<Cita> findByServicioId(Integer servicioId) {
		// TODO Auto-generated method stub
		return null;
	}

	@Override
	public List<Cita> findByFecha(Date fecha) {
		// TODO Auto-generated method stub
		return null;
	}

	@Override
	public List<Cita> findAllById(List<Integer> citasIds) {
		// TODO Auto-generated method stub
		return null;
	}

}
