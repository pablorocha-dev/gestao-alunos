package br.edu.ifpa.gestaoalunos.service;

import br.edu.ifpa.gestaoalunos.dto.MatriculaRequest;
import br.edu.ifpa.gestaoalunos.dto.MatriculaResponse;
import br.edu.ifpa.gestaoalunos.entity.Aluno;
import br.edu.ifpa.gestaoalunos.entity.Curso;
import br.edu.ifpa.gestaoalunos.entity.Matricula;
import br.edu.ifpa.gestaoalunos.entity.enums.StatusMatricula;
import br.edu.ifpa.gestaoalunos.repository.AlunoRepository;
import br.edu.ifpa.gestaoalunos.repository.CursoRepository;
import br.edu.ifpa.gestaoalunos.repository.MatriculaRepository;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;

import java.time.LocalDate;
import java.util.List;
import java.util.UUID;

@Service
public class MatriculaService {

    private final MatriculaRepository matriculaRepository;
    private final AlunoRepository alunoRepository;
    private final CursoRepository cursoRepository;

    public MatriculaService(MatriculaRepository matriculaRepository,
                            AlunoRepository alunoRepository,
                            CursoRepository cursoRepository) {
        this.matriculaRepository = matriculaRepository;
        this.alunoRepository = alunoRepository;
        this.cursoRepository = cursoRepository;
    }

    public List<MatriculaResponse> listar() {
        return matriculaRepository.findAll().stream()
                .map(MatriculaResponse::fromEntity)
                .toList();
    }

    public MatriculaResponse criar(MatriculaRequest request) {
        Aluno aluno = alunoRepository.findById(request.alunoId())
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "Aluno não encontrado."));
        Curso curso = cursoRepository.findById(request.cursoId())
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "Curso não encontrado."));

        StatusMatricula status = request.status() != null ? request.status() : StatusMatricula.ATIVA;

        if (status == StatusMatricula.ATIVA) {
            if (matriculaRepository.existsByAlunoIdAndCursoIdAndStatus(aluno.getId(), curso.getId(), StatusMatricula.ATIVA)) {
                throw new ResponseStatusException(HttpStatus.CONFLICT, "Aluno já possui matrícula ativa neste curso.");
            }
            if (matriculaRepository.countByCursoIdAndStatus(curso.getId(), StatusMatricula.ATIVA) >= curso.getVagas()) {
                throw new ResponseStatusException(HttpStatus.CONFLICT, "Não há vagas disponíveis neste curso.");
            }
        }

        String numero = "MAT-" + LocalDate.now().getYear() + "-"
                + UUID.randomUUID().toString().substring(0, 6).toUpperCase();

        Matricula matricula = new Matricula(numero, LocalDate.now(), status, aluno, curso);
        return MatriculaResponse.fromEntity(matriculaRepository.save(matricula));
    }

    public MatriculaResponse alterarStatus(Long id, StatusMatricula novoStatus) {
        Matricula matricula = matriculaRepository.findById(id)
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "Matrícula não encontrada."));

        matricula.alterarStatus(novoStatus);
        return MatriculaResponse.fromEntity(matriculaRepository.save(matricula));
    }
}