package br.edu.ifpa.gestaoalunos.controller;

import br.edu.ifpa.gestaoalunos.dto.MatriculaRequest;
import br.edu.ifpa.gestaoalunos.dto.MatriculaResponse;
import br.edu.ifpa.gestaoalunos.entity.enums.StatusMatricula;
import br.edu.ifpa.gestaoalunos.service.MatriculaService;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/v1/matriculas")
public class MatriculaController {

    private final MatriculaService matriculaService;

    public MatriculaController(MatriculaService matriculaService) {
        this.matriculaService = matriculaService;
    }

    @GetMapping
    public ResponseEntity<List<MatriculaResponse>> listar() {
        return ResponseEntity.ok(matriculaService.listar());
    }

    @PostMapping
    public ResponseEntity<MatriculaResponse> criar(@RequestBody @Valid MatriculaRequest request) {
        return ResponseEntity.status(HttpStatus.CREATED).body(matriculaService.criar(request));
    }

    @PatchMapping("/{id}/status")
    public ResponseEntity<MatriculaResponse> alterarStatus(
            @PathVariable Long id,
            @RequestParam StatusMatricula status) {
        return ResponseEntity.ok(matriculaService.alterarStatus(id, status));
    }
}