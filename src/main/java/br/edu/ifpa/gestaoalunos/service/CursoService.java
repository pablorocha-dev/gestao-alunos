package br.edu.ifpa.gestaoalunos.service;

import br.edu.ifpa.gestaoalunos.dto.CursoRequest;
import br.edu.ifpa.gestaoalunos.dto.CursoResponse;
import br.edu.ifpa.gestaoalunos.entity.Curso;
import br.edu.ifpa.gestaoalunos.repository.CursoRepository;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;

import java.util.List;

@Service
public class CursoService {

    private final CursoRepository cursoRepository;

    public CursoService(CursoRepository cursoRepository) {
        this.cursoRepository = cursoRepository;
    }

    public List<CursoResponse> listar() {
        return cursoRepository.findAll().stream()
                .map(CursoResponse::fromEntity)
                .toList();
    }

    public CursoResponse buscarPorId(Long id) {
        Curso curso = cursoRepository.findById(id)
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "Curso não encontrado."));
        return CursoResponse.fromEntity(curso);
    }

    public CursoResponse criar(CursoRequest request) {
        if (cursoRepository.existsByCodigoIgnoreCase(request.codigo())) {
            throw new ResponseStatusException(HttpStatus.CONFLICT, "Já existe um curso com este código.");
        }

        Curso curso = new Curso(request.nome(), request.codigo(), request.cargaHoraria(), request.vagas());
        return CursoResponse.fromEntity(cursoRepository.save(curso));
    }
}