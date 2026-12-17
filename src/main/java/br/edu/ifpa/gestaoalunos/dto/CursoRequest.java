package br.edu.ifpa.gestaoalunos.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;
import jakarta.validation.constraints.PositiveOrZero;
import jakarta.validation.constraints.Size;

public record CursoRequest(
        @NotBlank(message = "Nome do curso é obrigatório.")
        @Size(max = 120, message = "Nome do curso deve ter no máximo 120 caracteres.")
        String nome,

        @NotBlank(message = "Código do curso é obrigatório.")
        @Size(max = 30, message = "Código do curso deve ter no máximo 30 caracteres.")
        String codigo,

        @NotNull(message = "Carga horária é obrigatória.")
        @Positive(message = "Carga horária deve ser maior que zero.")
        Integer cargaHoraria,

        @NotNull(message = "Quantidade de vagas é obrigatória.")
        @PositiveOrZero(message = "Quantidade de vagas não pode ser negativa.")
        Integer vagas
) {}