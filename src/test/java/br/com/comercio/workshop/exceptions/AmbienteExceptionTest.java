package br.com.comercio.workshop.exceptions;

import static org.junit.jupiter.api.Assertions.assertEquals;
import org.junit.jupiter.api.Test;

class AmbienteExceptionTest {

    @Test
    void testConstructorWithMessage() {
        String errorMessage = "Ambiente inválido";
        AmbienteException exception = new AmbienteException(errorMessage);

        assertEquals(errorMessage, exception.getMessage());
    }
}

