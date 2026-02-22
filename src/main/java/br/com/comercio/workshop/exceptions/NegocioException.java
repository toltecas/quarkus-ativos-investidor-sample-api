package br.com.comercio.workshop.exceptions;

import br.com.comercio.workshop.common.Mensagem;

public class NegocioException extends Exception {

    private static final long serialVersionUID = -4586161317785270480L;

    final transient Mensagem mensagem;

    public NegocioException(Mensagem mensagem) {
        this.mensagem = mensagem;
    }

    public Mensagem getMensagem() {
        return mensagem;
    }

}
