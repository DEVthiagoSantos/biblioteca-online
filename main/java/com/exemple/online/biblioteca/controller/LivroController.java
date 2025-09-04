package com.exemple.online.biblioteca.controller;

import com.exemple.online.biblioteca.model.LivrosModel;
import com.exemple.online.biblioteca.model.UsuariosModel;
import com.exemple.online.biblioteca.repository.LivroRepository;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/livros")
public class LivroController {

    private final LivroRepository livroRepository;

    public LivroController(LivroRepository livroRepository) {
        this.livroRepository = livroRepository;
    }

    // GET
    @GetMapping
    public List<LivrosModel> listarLivros() {
        return livroRepository.findAll();
    }

    // POST
    @PostMapping
    public LivrosModel salvarLivro(@RequestBody LivrosModel livrosModel) {
        return livroRepository.save(livrosModel);
    }

    // DELETE
    @DeleteMapping
    public void deletarLivro(@RequestBody LivrosModel livrosModel) {
        livroRepository.delete(livrosModel);
    }
}
