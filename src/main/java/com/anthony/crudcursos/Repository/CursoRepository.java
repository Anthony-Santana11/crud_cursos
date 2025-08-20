package com.anthony.crudcursos.Repository;

import com.anthony.crudcursos.Entity.CursoEntity;
import org.springframework.data.jpa.repository.JpaRepository;

import javax.swing.text.html.Option;
import java.util.Optional;
import java.util.UUID;

public interface CursoRepository extends JpaRepository <CursoEntity, UUID> {
    Optional<CursoEntity> findByName(String name);
    Optional<CursoEntity> findById(UUID id);
    Optional<CursoEntity> findByCategory(String category);
    Optional<CursoEntity> findByActive(Boolean active);
}
