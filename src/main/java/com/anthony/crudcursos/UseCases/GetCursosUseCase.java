package com.anthony.crudcursos.UseCases;


import com.anthony.crudcursos.Entity.CursoEntity;
import com.anthony.crudcursos.Repository.CursoRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.web.bind.annotation.GetMapping;

import java.util.List;
import java.util.Optional;
import java.util.UUID;

@Service
public class GetCursosUseCase {

    @Autowired
    private CursoRepository cursoRepository;


    public List<CursoEntity> execute() {
        return this.cursoRepository.findAll();
    }


    public Optional<CursoEntity> findById(UUID id) {
        return this.cursoRepository.findById(id);
    }
}
