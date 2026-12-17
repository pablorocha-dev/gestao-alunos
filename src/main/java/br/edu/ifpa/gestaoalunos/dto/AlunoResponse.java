package br.edu.ifpa.gestaoalunos.dto;

import br.edu.ifpa.gestaoalunos.entity.Aluno;

public record AlunoResponse(
        Long id,
        String nome,
        String email,
        String cpf,
        String cep,
        String logradouro,
        String bairro,
        String cidade,
        String uf
) {
    public static AlunoResponse fromEntity(Aluno aluno) {
        return new AlunoResponse(
                aluno.getId(),
                aluno.getNome(),
                aluno.getEmail(),
                aluno.getCpf(),
                aluno.getCep(),
                aluno.getLogradouro(),
                aluno.getBairro(),
                aluno.getCidade(),
                aluno.getUf()
        );
    }
}