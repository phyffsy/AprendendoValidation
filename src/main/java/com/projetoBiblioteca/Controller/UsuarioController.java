package com.projetoBiblioteca.Controller;

import java.util.List;

import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.projetoBiblioteca.Entity.Usuario;
import com.projetoBiblioteca.Service.UsuarioService;

@RestController
@RequestMapping("/Usuario")

public class UsuarioController {
	private final UsuarioService usuarioservice;
	
	public UsuarioController(UsuarioService usuarioService) {
		this.usuarioservice = usuarioService;
	}
	
	
    @GetMapping
    public List<Usuario> listarUsuarios() {
    	return usuarioservice.listarUsuarios();
    }

    
    @GetMapping("/{id}")
    public Usuario buscarPorId(@PathVariable Long id) {
        return usuarioservice.buscarPorId(id);
    }

    
    @PostMapping
    public Usuario salvarUsuario(@RequestBody Usuario usuario) {
        return usuarioservice.salvarUsuario(usuario);
    }

    
    @DeleteMapping("/{id}")
    public void deletarUsuario(@PathVariable Long id) {
        usuarioservice.deletar(id);
    }

}
