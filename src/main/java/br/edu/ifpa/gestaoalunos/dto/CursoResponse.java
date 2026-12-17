package br.edu.ifpa.gestaoalunos.dto;

import br.edu.ifpa.gestaoalunos.entity.Curso;

public record CursoResponse(
        Long id,
        String nome,
        String codigo,
        Integer cargaHoraria,
        Integer vagas
) {
    public static CursoResponse fromEntity(Curso curso) {
        return new CursoResponse(
                curso.getId(),
                curso.getNome(),
                curso.getCodigo(),
                curso.getCargaHoraria(),
                curso.getVagas()
        );
    }
}