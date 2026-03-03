package com.projetoBiblioteca.Repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.projetoBiblioteca.Entity.Usuario;

public interface UsuarioRepository extends JpaRepository<Usuario, Long>{

	
}
