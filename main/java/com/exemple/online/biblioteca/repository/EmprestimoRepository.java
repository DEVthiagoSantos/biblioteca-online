package com.exemple.online.biblioteca.repository;

import com.exemple.online.biblioteca.model.EmprestimoModel;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface EmprestimoRepository extends JpaRepository<EmprestimoModel, Long> {
    List<EmprestimoModel> id(Long id);
}
