package br.com.boletoseguro.excecoes;

public class BoletoInvalidoException extends RuntimeException {
    public BoletoInvalidoException(String mensagem) {
        super(mensagem);
    }
}
