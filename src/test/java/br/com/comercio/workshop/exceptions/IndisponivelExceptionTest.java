package br.com.comercio.workshop.exceptions;

import static org.junit.jupiter.api.Assertions.assertEquals;
import org.junit.jupiter.api.Test;

class IndisponivelExceptionTest {

    @Test
    void testConstructorWithMessage() {
        String errorMessage = "Serviço indisponível";
        IndisponivelException exception = new IndisponivelException(errorMessage);

        assertEquals(errorMessage, exception.getMessage());
    }
}
