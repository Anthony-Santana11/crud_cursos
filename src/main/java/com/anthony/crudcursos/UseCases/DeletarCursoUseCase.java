package com.anthony.crudcursos.UseCases;


import com.anthony.crudcursos.Entity.CursoEntity;
import com.anthony.crudcursos.Repository.CursoRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class DeletarCursoUseCase {

    @Autowired
    private CursoRepository cursoRepository;

    public CursoEntity execute (CursoEntity cursoEntity) {
        this.cursoRepository.findById(cursoEntity.getId())
                .orElseThrow(() -> new RuntimeException("Curso não encontrado com o ID: " + cursoEntity.getId()));

        this.cursoRepository.delete(cursoEntity);
        return cursoEntity;
    }

}
