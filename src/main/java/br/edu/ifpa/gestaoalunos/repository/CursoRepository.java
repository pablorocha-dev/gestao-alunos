package br.edu.ifpa.gestaoalunos.repository;

import br.edu.ifpa.gestaoalunos.entity.Curso;
import org.springframework.data.jpa.repository.JpaRepository;

public interface CursoRepository extends JpaRepository<Curso, Long> {
    boolean existsByCodigoIgnoreCase(String codigo);
}