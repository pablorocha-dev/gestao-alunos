package br.edu.ifpa.gestaoalunos.exception;

import java.time.Instant;
import java.util.Map;

public record ErroResponse(
        Instant timestamp,
        int status,
        String erro,
        String mensagem,
        String caminho,
        Map<String, String> campos
) {
    public static ErroResponse of(int status, String erro, String mensagem, String caminho) {
        return new ErroResponse(Instant.now(), status, erro, mensagem, caminho, Map.of());
    }

    public static ErroResponse ofValidation(int status, String mensagem, String caminho, Map<String, String> campos) {
        return new ErroResponse(Instant.now(), status, "Erro de validação", mensagem, caminho, campos);
    }
}