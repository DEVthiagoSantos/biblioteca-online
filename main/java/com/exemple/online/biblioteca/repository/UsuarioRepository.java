package com.exemple.online.biblioteca.repository;

import com.exemple.online.biblioteca.model.UsuariosModel;
import org.springframework.data.jpa.repository.JpaRepository;

public interface UsuarioRepository extends JpaRepository<UsuariosModel, Long> {
}
