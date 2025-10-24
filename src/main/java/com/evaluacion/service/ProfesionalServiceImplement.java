package com.evaluacion.service;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.evaluacion.model.Profesional;
import com.evaluacion.repository.ProfesionalRepository;

@Service
public class ProfesionalServiceImplement implements ProfesionalService {

	@Autowired
	private ProfesionalRepository profesionalRepository;

	@Override
	public List<Profesional> listAll() {
		return profesionalRepository.findAll();
	}

	@Override
	public Optional<Profesional> getById(Integer id) {
		return profesionalRepository.findById(id);
	}

	@Override
	public Profesional save(Profesional profesional) {
		if (profesional == null) {
			throw new IllegalArgumentException("El profesional no puede ser nulo");
		}
		return profesionalRepository.save(profesional);
	}

	@Override
	public void delete(Integer id) {
		profesionalRepository.deleteById(id);

	}

}
