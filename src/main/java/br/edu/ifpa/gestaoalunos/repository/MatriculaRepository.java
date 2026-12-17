package br.edu.ifpa.gestaoalunos.repository;

import br.edu.ifpa.gestaoalunos.entity.Matricula;
import br.edu.ifpa.gestaoalunos.entity.enums.StatusMatricula;
import org.springframework.data.jpa.repository.EntityGraph;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;
import java.util.Optional;

public interface MatriculaRepository extends JpaRepository<Matricula, Long> {

    @Override
    @EntityGraph(attributePaths = {"aluno", "curso"})
    List<Matricula> findAll();

    @Override
    @EntityGraph(attributePaths = {"aluno", "curso"})
    Optional<Matricula> findById(Long id);

    boolean existsByAlunoIdAndCursoIdAndStatus(Long alunoId, Long cursoId, StatusMatricula status);
    boolean existsByAlunoId(Long alunoId);
    long countByCursoIdAndStatus(Long cursoId, StatusMatricula status);
}