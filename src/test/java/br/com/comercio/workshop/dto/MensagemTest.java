package br.com.comercio.workshop.dto;

import br.com.comercio.workshop.common.Mensagem;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class MensagemTest {

    @Test
    void testMensagemConstructor() {
        Integer retorno = 1;
        String mensagem = "Dados requeridos não informados.";

        Mensagem mensagemObj = new Mensagem(retorno, mensagem);

        assertEquals(retorno, mensagemObj.getRetorno());
        assertEquals(mensagem, mensagemObj.getMessage());
    }

    @Test
    void testGetSetRetorno() {
        Mensagem mensagemObj = new Mensagem();
        Integer retorno = 1;

        mensagemObj.setRetorno(retorno);

        assertEquals(retorno, mensagemObj.getRetorno());
    }

    @Test
    void testGetSetMessage() {
        Mensagem mensagemObj = new Mensagem();
        String mensagem = "Dados requeridos não informados.";

        mensagemObj.setMessage(mensagem);

        assertEquals(mensagem, mensagemObj.getMessage());
    }

    @Test
    void testDefaultConstructor() {
        Mensagem mensagemObj = new Mensagem();

        assertNull(mensagemObj.getRetorno());
        assertNull(mensagemObj.getMessage());
    }

    @Test
    void testSetRetorno_Null() {
        Mensagem mensagemObj = new Mensagem();

        mensagemObj.setRetorno(null);

        assertNull(mensagemObj.getRetorno());
    }

    @Test
    void testSetMessage_Null() {
        Mensagem mensagemObj = new Mensagem();

        mensagemObj.setMessage(null);

        assertNull(mensagemObj.getMessage());
    }
}
