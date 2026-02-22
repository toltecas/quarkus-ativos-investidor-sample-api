package br.com.comercio.workshop.exceptions;

import static org.junit.jupiter.api.Assertions.assertEquals;
import org.junit.jupiter.api.Test;

class NaoEncontradoExceptionTest {

    @Test
    void testConstructorWithMessage() {
        String errorMessage = "Recurso não encontrado";
        NaoEncontradoException exception = new NaoEncontradoException(errorMessage);

        assertEquals(errorMessage, exception.getMessage());
    }
}
