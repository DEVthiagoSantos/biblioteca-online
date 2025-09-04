package com.exemple.online.biblioteca.controller;

import com.exemple.online.biblioteca.model.UsuariosModel;
import com.exemple.online.biblioteca.repository.UsuarioRepository;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/usuario")
public class UsuarioController {

    private final UsuarioRepository usuarioRepository;

    public UsuarioController(UsuarioRepository usuarioRepository) {
        this.usuarioRepository = usuarioRepository;
    }

    // GET
    @GetMapping
    public List<UsuariosModel> listarUsuarios() {
        return usuarioRepository.findAll();
    }

    // POST
    @PostMapping
    public UsuariosModel adicionarUsuario(@RequestBody UsuariosModel usuariosModel) {
        return usuarioRepository.save(usuariosModel);
    }

    // DELEtE
    @DeleteMapping("/{id}")
    public void removerUsuario(@PathVariable Long id) {
        usuarioRepository.deleteById(id);
    }
}
