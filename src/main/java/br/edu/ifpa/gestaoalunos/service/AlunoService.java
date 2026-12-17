package br.edu.ifpa.gestaoalunos.service;

import br.edu.ifpa.gestaoalunos.client.ViaCepClient;
import br.edu.ifpa.gestaoalunos.dto.AlunoRequest;
import br.edu.ifpa.gestaoalunos.dto.AlunoResponse;
import br.edu.ifpa.gestaoalunos.dto.ViaCepResponse;
import br.edu.ifpa.gestaoalunos.entity.Aluno;
import br.edu.ifpa.gestaoalunos.exception.RecursoNaoEncontradoException;
import br.edu.ifpa.gestaoalunos.exception.RegraDeNegocioException;
import br.edu.ifpa.gestaoalunos.repository.AlunoRepository;
import br.edu.ifpa.gestaoalunos.repository.MatriculaRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class AlunoService {

    private final AlunoRepository alunoRepository;
    private final MatriculaRepository matriculaRepository;
    private final ViaCepClient viaCepClient;

    public AlunoService(AlunoRepository alunoRepository,
                        MatriculaRepository matriculaRepository,
                        ViaCepClient viaCepClient) {
        this.alunoRepository = alunoRepository;
        this.matriculaRepository = matriculaRepository;
        this.viaCepClient = viaCepClient;
    }

    public List<AlunoResponse> listar() {
        return alunoRepository.findAll().stream()
                .map(AlunoResponse::fromEntity)
                .toList();
    }

    public AlunoResponse buscarPorId(Long id) {
        Aluno aluno = alunoRepository.findById(id)
                .orElseThrow(() -> new RecursoNaoEncontradoException("Aluno não encontrado."));
        return AlunoResponse.fromEntity(aluno);
    }

    public AlunoResponse criar(AlunoRequest request) {
        if (alunoRepository.existsByEmailIgnoreCase(request.email())) {
            throw new RegraDeNegocioException("E-mail já cadastrado.");
        }
        if (alunoRepository.existsByCpf(request.cpf())) {
            throw new RegraDeNegocioException("CPF já cadastrado.");
        }

        String cepLimpo = request.cep().replaceAll("\\D", "");
        ViaCepResponse endereco = viaCepClient.buscarPorCep(cepLimpo);

        Aluno aluno = new Aluno(
                request.nome(),
                request.email(),
                request.cpf(),
                cepLimpo,
                endereco.logradouro(),
                endereco.bairro(),
                endereco.localidade(),
                endereco.uf()
        );

        return AlunoResponse.fromEntity(alunoRepository.save(aluno));
    }

    public AlunoResponse atualizar(Long id, AlunoRequest request) {
        Aluno aluno = alunoRepository.findById(id)
                .orElseThrow(() -> new RecursoNaoEncontradoException("Aluno não encontrado."));

        if (alunoRepository.existsByEmailIgnoreCaseAndIdNot(request.email(), id)) {
            throw new RegraDeNegocioException("E-mail já cadastrado para outro aluno.");
        }
        if (alunoRepository.existsByCpfAndIdNot(request.cpf(), id)) {
            throw new RegraDeNegocioException("CPF já cadastrado para outro aluno.");
        }

        String cepLimpo = request.cep().replaceAll("\\D", "");
        ViaCepResponse endereco = viaCepClient.buscarPorCep(cepLimpo);

        aluno.atualizarDados(
                request.nome(),
                request.email(),
                request.cpf(),
                cepLimpo,
                endereco.logradouro(),
                endereco.bairro(),
                endereco.localidade(),
                endereco.uf()
        );

        return AlunoResponse.fromEntity(alunoRepository.save(aluno));
    }

    public void deletar(Long id) {
        if (!alunoRepository.existsById(id)) {
            throw new RecursoNaoEncontradoException("Aluno não encontrado.");
        }
        if (matriculaRepository.existsByAlunoId(id)) {
            throw new RegraDeNegocioException("Não é possível excluir aluno com matrículas vinculadas.");
        }
        alunoRepository.deleteById(id);
    }
}