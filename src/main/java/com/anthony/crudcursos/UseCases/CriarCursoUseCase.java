package com.anthony.crudcursos.UseCases;

import com.anthony.crudcursos.Entity.CursoEntity;
import com.anthony.crudcursos.Repository.CursoRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class CriarCursoUseCase {

    @Autowired
    private CursoRepository cursoRepository;

    public CursoEntity execute (CursoEntity cursoEntity) {
        this.cursoRepository.findByName(cursoEntity.getName())
                .ifPresent ( curso -> {
                    throw new RuntimeException("Curso já cadastrado com o nome: " + curso.getName());
                });

        return this.cursoRepository.save(cursoEntity);
    }

}
