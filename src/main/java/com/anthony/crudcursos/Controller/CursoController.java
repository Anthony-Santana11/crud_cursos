package com.anthony.crudcursos.Controller;


import com.anthony.crudcursos.DTO.CursoStatusDTO;
import com.anthony.crudcursos.Entity.CursoEntity;
import com.anthony.crudcursos.UseCases.*;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Optional;
import java.util.UUID;

@RestController
@RequestMapping("/cursos")
public class CursoController {

    @Autowired
    private CriarCursoUseCase criarCursoUseCase;

    @Autowired
    private DeletarCursoUseCase deletarCursoUseCase;

    @Autowired
    private GetCursosUseCase getCursosUseCase;

    @Autowired
    private UpdateCursosUseCase updateCursosUseCase;
    
    @Autowired
    private GetStatusUseCase getStatusUseCase;



    @GetMapping("/listar")
    public List<CursoEntity> listarCursos() {
        return this.getCursosUseCase.execute();
    }


    @PostMapping("/criar")
    public CursoEntity criarCurso(@Valid @RequestBody CursoEntity cursoEntity) {
        try {
            return this.criarCursoUseCase.execute(cursoEntity);
        } catch (Exception e) {
            e.printStackTrace();
            throw e; // opcional: relança a exceção para o Spring tratar
        }
    }

    @PutMapping("/atualizar/{id}")
    public CursoEntity atualizarCurso(@Valid @RequestBody CursoEntity cursoEntity, @PathVariable UUID id) {
        return this.updateCursosUseCase.execute(cursoEntity, id);

    }

    @DeleteMapping("/deletar/{id}")
    public CursoEntity deletarCurso(@PathVariable UUID id) {
        CursoEntity cursoEntity = new CursoEntity();
        cursoEntity.setId(id);
        return this.deletarCursoUseCase.execute(cursoEntity);

}


    // Controller
    @PatchMapping("/status/{id}")
    public ResponseEntity<CursoStatusDTO> verificarStatusCurso(@PathVariable UUID id) {
        Optional<CursoEntity> curso = getCursosUseCase.findById(id);
        return curso
                .map(c -> ResponseEntity.ok(new CursoStatusDTO(c.getActive())))
                .orElseGet(() -> ResponseEntity.notFound().build());
    }




}
