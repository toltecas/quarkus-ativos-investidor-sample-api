package br.com.comercio.workshop.exceptions;

import br.com.comercio.workshop.common.Mensagem;
import static org.junit.jupiter.api.Assertions.assertEquals;
import org.junit.jupiter.api.Test;

class NegocioExceptionTest {

    @Test
    void testConstructorWithMensagem() {
        Mensagem mensagem = new Mensagem(1, "Alguma descrição de erro");
        NegocioException exception = new NegocioException(mensagem);

        assertEquals(mensagem, exception.getMensagem());
    }
}
