package br.edu.ifpa.gestaoalunos.dto;

import br.edu.ifpa.gestaoalunos.entity.Matricula;
import br.edu.ifpa.gestaoalunos.entity.enums.StatusMatricula;

import java.time.LocalDate;

public record MatriculaResponse(
        Long id,
        String numeroMatricula,
        LocalDate dataMatricula,
        StatusMatricula status,
        Long alunoId,
        String alunoNome,
        Long cursoId,
        String cursoNome,
        String cursoCodigo
) {
    public static MatriculaResponse fromEntity(Matricula matricula) {
        return new MatriculaResponse(
                matricula.getId(),
                matricula.getNumeroMatricula(),
                matricula.getDataMatricula(),
                matricula.getStatus(),
                matricula.getAluno().getId(),
                matricula.getAluno().getNome(),
                matricula.getCurso().getId(),
                matricula.getCurso().getNome(),
                matricula.getCurso().getCodigo()
        );
    }
}