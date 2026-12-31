package br.com.escritorio.gestao_juridica.exception;

public class RegraNegocioException extends RuntimeException {
    public RegraNegocioException (String mensagem) {
        super(mensagem);
    }
}
