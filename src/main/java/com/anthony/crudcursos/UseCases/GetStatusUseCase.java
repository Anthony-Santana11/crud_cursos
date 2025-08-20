package com.anthony.crudcursos.UseCases;

import com.anthony.crudcursos.Entity.CursoEntity;
import com.anthony.crudcursos.Repository.CursoRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class GetStatusUseCase {

    @Autowired
    private CursoRepository cursoRepository;

    public Optional<CursoEntity> execute (Boolean active) {
        return this.cursoRepository.findByActive(active);
    }

}
