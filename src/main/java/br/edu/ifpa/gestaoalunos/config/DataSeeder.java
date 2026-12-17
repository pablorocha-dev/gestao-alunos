package br.edu.ifpa.gestaoalunos.config;

import br.edu.ifpa.gestaoalunos.entity.Aluno;
import br.edu.ifpa.gestaoalunos.entity.Curso;
import br.edu.ifpa.gestaoalunos.repository.AlunoRepository;
import br.edu.ifpa.gestaoalunos.repository.CursoRepository;
import org.springframework.boot.CommandLineRunner;
import org.springframework.context.annotation.Configuration;

@Configuration
public class DataSeeder implements CommandLineRunner {

    private final CursoRepository cursoRepository;
    private final AlunoRepository alunoRepository;

    public DataSeeder(CursoRepository cursoRepository, AlunoRepository alunoRepository) {
        this.cursoRepository = cursoRepository;
        this.alunoRepository = alunoRepository;
    }

    @Override
    public void run(String... args) {
        if (cursoRepository.count() == 0) {
            cursoRepository.save(new Curso("Ciência da Computação", "CC-2026", 3200, 40));
            cursoRepository.save(new Curso("Análise e Desenvolvimento de Sistemas", "ADS-2026", 2400, 35));
        }

        if (alunoRepository.count() == 0) {
            alunoRepository.save(new Aluno(
                    "Maria Silva",
                    "maria@ifpa.edu.br",
                    "12345678901",
                    "68455901",
                    "Rodovia BR-422",
                    "Vila Permanente",
                    "Tucuruí",
                    "PA"
            ));
        }
    }
}