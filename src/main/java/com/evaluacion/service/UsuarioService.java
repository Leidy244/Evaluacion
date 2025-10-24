package com.evaluacion.service;

import java.util.List;
import java.util.Optional;

import com.evaluacion.model.Usuario;

public interface UsuarioService {

	List<Usuario> listAll(); // Listar todos los usuarios

	Optional<Usuario> getById(Integer id); // Buscar usuario por id

	Usuario save(Usuario usuario); // Guardar o actualizar

	void delete(Integer id); // Eliminar por id

}
