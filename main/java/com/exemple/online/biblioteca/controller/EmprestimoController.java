package com.exemple.online.biblioteca.controller;

import com.exemple.online.biblioteca.model.EmprestimoModel;
import com.exemple.online.biblioteca.service.EmprestimoService;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/emprestimos")
public class EmprestimoController {

    private final EmprestimoService emprestimoService;

    public EmprestimoController(EmprestimoService emprestimoService) {
        this.emprestimoService = emprestimoService;
    }

    // GET - listar todos
    @GetMapping
    public List<EmprestimoModel> listarEmprestimos() {
        return emprestimoService.listarEmprestimos();
    }

    // POST - criar emprestimo
    @PostMapping
    public EmprestimoModel realizarEmprestimo(
            @RequestParam Long usuarioId,
            @RequestParam Long livrosId
    ) {
        return emprestimoService.realizarEmprestimo(usuarioId, livrosId);
    }

    // PUT - devolver livro
    @PutMapping
    public EmprestimoModel devolverLivro(@PathVariable Long id) {
        return emprestimoService.devolverLivro(id);
    }
}
