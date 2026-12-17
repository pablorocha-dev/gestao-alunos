package br.edu.ifpa.gestaoalunos.client;

import br.edu.ifpa.gestaoalunos.dto.ViaCepResponse;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.http.HttpStatus;
import org.springframework.http.client.SimpleClientHttpRequestFactory;
import org.springframework.stereotype.Component;
import org.springframework.web.client.RestClient;
import org.springframework.web.client.RestClientException;
import org.springframework.web.server.ResponseStatusException;

import java.time.Duration;

@Component
public class ViaCepClient {

    private final RestClient restClient;

    public ViaCepClient(@Value("${viacep.base-url:https://viacep.com.br}") String baseUrl) {
        SimpleClientHttpRequestFactory factory = new SimpleClientHttpRequestFactory();
        factory.setConnectTimeout(Duration.ofSeconds(3));
        factory.setReadTimeout(Duration.ofSeconds(5));

        this.restClient = RestClient.builder()
                .baseUrl(baseUrl)
                .requestFactory(factory)
                .build();
    }

    public ViaCepResponse buscarPorCep(String cep) {
        String cepLimpo = cep.replaceAll("\\D", "");

        try {
            ViaCepResponse response = restClient.get()
                    .uri("/ws/{cep}/json/", cepLimpo)
                    .retrieve()
                    .body(ViaCepResponse.class);

            if (response == null || Boolean.TRUE.equals(response.erro())) {
                throw new ResponseStatusException(HttpStatus.NOT_FOUND, "CEP não encontrado no ViaCEP: " + cepLimpo);
            }
            return response;
        } catch (ResponseStatusException ex) {
            throw ex;
        } catch (RestClientException ex) {
            throw new ResponseStatusException(HttpStatus.BAD_GATEWAY, "Erro ao consultar o serviço ViaCEP.");
        }
    }
}