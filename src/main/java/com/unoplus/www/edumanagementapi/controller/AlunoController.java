package com.unoplus.www.edumanagementapi.controller;

import com.unoplus.www.edumanagementapi.domain.dtos.AlunoDTORequest;
import com.unoplus.www.edumanagementapi.domain.dtos.AlunoDTOResponse;
import com.unoplus.www.edumanagementapi.domain.dtos.MatriculaDTO;
import com.unoplus.www.edumanagementapi.service.AlunoService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import jakarta.validation.Valid;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/alunos")
public class AlunoController {
    private final AlunoService alunoService;

    public AlunoController(AlunoService alunoService) {
       this.alunoService = alunoService;
    }

    @PostMapping
    public ResponseEntity<AlunoDTOResponse> criar(@Valid @RequestBody AlunoDTORequest request) {
        return ResponseEntity.status(HttpStatus.CREATED).body(alunoService.salvar(request));
    }

    @GetMapping
    public List<AlunoDTOResponse> listarTodos() {
        return alunoService.listarTodos();
    }

    @GetMapping("/{id}/matriculas")
    public List<MatriculaDTO> listarMatriculas(@PathVariable Long id) {
        return alunoService.listarMatriculas(id);
    }

    @PutMapping("/{id}")
    public ResponseEntity<AlunoDTOResponse> atualizar(@PathVariable Long id, @RequestBody AlunoDTORequest request) {
        return ResponseEntity.ok(alunoService.atualizar(id, request));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> remover(@PathVariable Long id) {
        alunoService.remover(id);
        return ResponseEntity.noContent().build();
    }
}
