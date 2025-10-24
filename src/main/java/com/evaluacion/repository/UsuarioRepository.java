package com.evaluacion.repository;

import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.evaluacion.model.Usuario;

@Repository
public interface UsuarioRepository extends JpaRepository<Usuario, Integer> {

	// buscar por nombre
	Optional<Usuario> findByNombre(String nombre);

	// buscar por email
	Usuario findByEmail(String email);
}
