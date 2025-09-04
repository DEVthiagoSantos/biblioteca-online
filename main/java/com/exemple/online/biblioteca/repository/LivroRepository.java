package com.exemple.online.biblioteca.repository;

import com.exemple.online.biblioteca.model.LivrosModel;
import org.springframework.data.jpa.repository.JpaRepository;

public interface LivroRepository extends JpaRepository<LivrosModel, Long> {
}
