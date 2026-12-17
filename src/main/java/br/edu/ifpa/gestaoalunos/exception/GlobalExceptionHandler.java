package br.edu.ifpa.gestaoalunos.exception;

import jakarta.servlet.http.HttpServletRequest;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.http.converter.HttpMessageNotReadableException;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;
import org.springframework.web.method.annotation.MethodArgumentTypeMismatchException;

import java.util.LinkedHashMap;
import java.util.Map;

@RestControllerAdvice
public class GlobalExceptionHandler {

    @ExceptionHandler(RecursoNaoEncontradoException.class)
    public ResponseEntity<ErroResponse> handleNotFound(
            RecursoNaoEncontradoException ex, HttpServletRequest request) {
        ErroResponse body = ErroResponse.of(
                HttpStatus.NOT_FOUND.value(),
                "Recurso não encontrado",
                ex.getMessage(),
                request.getRequestURI()
        );
        return ResponseEntity.status(HttpStatus.NOT_FOUND).body(body);
    }

    @ExceptionHandler(RegraDeNegocioException.class)
    public ResponseEntity<ErroResponse> handleBusinessRule(
            RegraDeNegocioException ex, HttpServletRequest request) {
        ErroResponse body = ErroResponse.of(
                HttpStatus.CONFLICT.value(),
                "Conflito de regra de negócio",
                ex.getMessage(),
                request.getRequestURI()
        );
        return ResponseEntity.status(HttpStatus.CONFLICT).body(body);
    }

    @ExceptionHandler(IntegracaoExternaException.class)
    public ResponseEntity<ErroResponse> handleExternalIntegration(
            IntegracaoExternaException ex, HttpServletRequest request) {
        ErroResponse body = ErroResponse.of(
                HttpStatus.BAD_GATEWAY.value(),
                "Erro de integração externa",
                ex.getMessage(),
                request.getRequestURI()
        );
        return ResponseEntity.status(HttpStatus.BAD_GATEWAY).body(body);
    }

    @ExceptionHandler(MethodArgumentNotValidException.class)
    public ResponseEntity<ErroResponse> handleValidation(
            MethodArgumentNotValidException ex, HttpServletRequest request) {
        Map<String, String> campos = new LinkedHashMap<>();
        ex.getBindingResult().getFieldErrors()
                .forEach(err -> campos.put(err.getField(), err.getDefaultMessage()));

        ErroResponse body = ErroResponse.ofValidation(
                HttpStatus.BAD_REQUEST.value(),
                "Um ou mais campos estão inválidos.",
                request.getRequestURI(),
                campos
        );
        return ResponseEntity.badRequest().body(body);
    }

    @ExceptionHandler({MethodArgumentTypeMismatchException.class, HttpMessageNotReadableException.class})
    public ResponseEntity<ErroResponse> handleBadRequest(
            Exception ex, HttpServletRequest request) {
        ErroResponse body = ErroResponse.of(
                HttpStatus.BAD_REQUEST.value(),
                "Requisição inválida",
                "Parâmetro ou corpo JSON inválido. Verifique os valores enviados.",
                request.getRequestURI()
        );
        return ResponseEntity.badRequest().body(body);
    }
}