package br.com.comercio.workshop.dto;

import static org.junit.jupiter.api.Assertions.assertEquals;

import br.com.comercio.workshop.common.ApiError;
import org.junit.jupiter.api.Test;

class ApiErrorTest {

    @Test
    void testConstructor() {
        int expectedCodigo = 404;
        String expectedDescricao = "Recurso não encontrado";
        String expectedOrientacao = "Verifique a URL ou o recurso solicitado.";
        ApiError apiError = new ApiError(expectedCodigo, expectedDescricao, expectedOrientacao);
        assertEquals(expectedCodigo, apiError.getCodigo());
        assertEquals(expectedDescricao, apiError.getDescricao());
        assertEquals(expectedOrientacao, apiError.getOrientacao());
    }

    @Test
    void testSettersAndGetters() {
        ApiError apiError = new ApiError(0, "", "");
        apiError.setCodigo(500);
        apiError.setDescricao("Erro Interno");
        apiError.setOrientacao("Tente novamente mais tarde");
        assertEquals(500, apiError.getCodigo());
        assertEquals("Erro Interno", apiError.getDescricao());
        assertEquals("Tente novamente mais tarde", apiError.getOrientacao());
    }

    @Test
    void testEmptyApiError() {
        ApiError apiError = new ApiError(0, "", "");
        assertEquals(0, apiError.getCodigo());
        assertEquals("", apiError.getDescricao());
        assertEquals("", apiError.getOrientacao());
    }
}
