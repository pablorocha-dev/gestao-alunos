package br.edu.ifpa.gestaoalunos.dto;

import br.edu.ifpa.gestaoalunos.entity.enums.StatusMatricula;
import jakarta.validation.constraints.NotNull;

public record MatriculaRequest(
        @NotNull(message = "O ID do aluno é obrigatório.")
        Long alunoId,

        @NotNull(message = "O ID do curso é obrigatório.")
        Long cursoId,

        StatusMatricula status
) {}