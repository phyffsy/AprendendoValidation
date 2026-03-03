package com.projetoBiblioteca.Service;
import java.util.List;

import org.springframework.stereotype.Service;

import com.projetoBiblioteca.Entity.Usuario;
import com.projetoBiblioteca.Repository.UsuarioRepository;

@Service
public class UsuarioService {
	
	final private UsuarioRepository Usuariorepository;

	public UsuarioService(UsuarioRepository usuariorepository) {
		this.Usuariorepository = usuariorepository;
	}
	
	public Usuario salvarUsuario(Usuario usuario) {
	    return Usuariorepository.save(usuario);
	}

	public List<Usuario> listarUsuarios() {
	    return Usuariorepository.findAll();
	}

	public Usuario buscarPorId(Long id) {
	    return Usuariorepository.findById(id).orElse(null);
	}

	public void deletar(Long id) {
	    Usuariorepository.deleteById(id);
	}
	
	
	
	
	
	
	
	
	
}
