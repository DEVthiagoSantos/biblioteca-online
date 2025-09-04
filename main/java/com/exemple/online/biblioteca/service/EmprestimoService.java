package com.exemple.online.biblioteca.service;

import com.exemple.online.biblioteca.model.EmprestimoModel;
import com.exemple.online.biblioteca.model.LivrosModel;
import com.exemple.online.biblioteca.model.UsuariosModel;
import com.exemple.online.biblioteca.repository.EmprestimoRepository;
import com.exemple.online.biblioteca.repository.LivroRepository;
import com.exemple.online.biblioteca.repository.UsuarioRepository;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.List;

@Service
public class EmprestimoService {

    private final EmprestimoRepository emprestimoRepository;
    private final LivroRepository livroRepository;
    private final UsuarioRepository usuarioRepository;

    public EmprestimoService(EmprestimoRepository emprestimoRepository
    , LivroRepository livroRepository
    , UsuarioRepository usuarioRepository) {
        this.emprestimoRepository = emprestimoRepository;
        this.livroRepository = livroRepository;
        this.usuarioRepository = usuarioRepository;
    }

    public List<EmprestimoModel> listarEmprestimos() {
        return emprestimoRepository.findAll();
    }

    public EmprestimoModel realizarEmprestimo(Long usuarioId, Long livroId) {
        UsuariosModel usuario = usuarioRepository.findById(usuarioId)
                .orElseThrow(() -> new RuntimeException("Usuario não encontrado"));
        LivrosModel livro = livroRepository.findById(livroId)
                .orElseThrow(() -> new RuntimeException("Livro não encontrado"));

        if (!livro.isDisponivel()) {
            throw new RuntimeException("Livro já emprestado");
        }

        livro.setDisponivel(false);
        livroRepository.save(livro);

        EmprestimoModel emprestimo = new EmprestimoModel();
        emprestimo.setUsuario(usuario);
        emprestimo.setDataEmprestimo(LocalDateTime.now());

        return emprestimoRepository.save(emprestimo);
    }

    public EmprestimoModel devolverLivro(Long emprestimoId) {
        EmprestimoModel emprestimo = emprestimoRepository.findById(emprestimoId)
                .orElseThrow(() -> new RuntimeException("Esse livro não foi emprestado"));

        LivrosModel livro = emprestimo.getLivro();
        livro.setDisponivel(true);
        livroRepository.save(livro);

        emprestimo.setDataDevolucao(LocalDateTime.now());
        return emprestimoRepository.save(emprestimo);
    }

}
