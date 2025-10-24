package com.evaluacion.service;

import java.util.List;
import java.util.Optional;
import com.evaluacion.repository.UsuarioRepository;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.evaluacion.model.Usuario;

@Service
public class UsuarioServiceImplement implements UsuarioService {

	@Autowired
	private UsuarioRepository usuarioRepository;

	@Override
	public List<Usuario> listAll() {
		return usuarioRepository.findAll();
	}

	@Override
	public Optional<Usuario> getById(Integer id) {
		return usuarioRepository.findById(id);
	}

	@Override
	public Usuario save(Usuario usuario) {
		return usuarioRepository.save(usuario);
	}

	@Override
	public void delete(Integer id) {
		usuarioRepository.deleteById(id);

	}

}
