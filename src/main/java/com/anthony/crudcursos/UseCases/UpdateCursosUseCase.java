package com.anthony.crudcursos.UseCases;

import com.anthony.crudcursos.Entity.CursoEntity;
import com.anthony.crudcursos.Repository.CursoRepository;
import jakarta.persistence.EntityNotFoundException;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.UUID;

@Service
public class UpdateCursosUseCase {

    @Autowired
    private CursoRepository cursoRepository;

    public CursoEntity execute (@Valid CursoEntity cursoUpdateDTO, UUID id) {
            CursoEntity cursoEntity = this.cursoRepository.findById(id)
                    .orElseThrow(( ) -> new EntityNotFoundException("Curso não Encontrado"));

            CursoEntity cursoAtualizado = CursoEntity.builder()
                    .id(cursoEntity.getId())
                    .createdAt(cursoEntity.getCreatedAt())
                    .name(cursoUpdateDTO.getName() != null ? cursoUpdateDTO.getName() : cursoEntity.getName())
                    .category(cursoUpdateDTO.getCategory() != null ? cursoUpdateDTO.getCategory() : cursoEntity.getCategory())
                    .active(cursoUpdateDTO.getActive() != null ? cursoUpdateDTO.getActive() : cursoEntity.getActive())
                    .updatedAt(cursoEntity.getUpdatedAt())
                    .build();

            return this.cursoRepository.save(cursoAtualizado);

    }

    public CursoEntity ChangeStatusCurso (CursoEntity status, UUID id) {
        CursoEntity cursoEntity = this.cursoRepository.findById(id)
                .orElseThrow(( ) -> new EntityNotFoundException("Curso não Encontrado"));

        CursoEntity cursoAtualizado = CursoEntity.builder()
                .id(cursoEntity.getId())
                .createdAt(cursoEntity.getCreatedAt())
                .name(cursoEntity.getName())
                .active(status.getActive())
                .updatedAt(cursoEntity.getUpdatedAt())
                .build();

        return this.cursoRepository.save(cursoAtualizado);
    }
}