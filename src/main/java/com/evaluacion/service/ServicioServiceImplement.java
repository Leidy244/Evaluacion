package com.evaluacion.service;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.evaluacion.model.Servicio;
import com.evaluacion.repository.ServicioRepository;

@Service
public class ServicioServiceImplement implements ServicioService {

	@Autowired
	private ServicioRepository servicioRepository;

	@Override
	public List<Servicio> listAll() {
		return servicioRepository.findAll();
	}

	@Override
	public Optional<Servicio> getById(Integer id) {
		return servicioRepository.findById(id);
	}

	@Override
	public Servicio save(Servicio servicio) {
		return servicioRepository.save(null);
	}

	@Override
	public void delete(Integer id) {
		servicioRepository.deleteById(id);
	}

}
