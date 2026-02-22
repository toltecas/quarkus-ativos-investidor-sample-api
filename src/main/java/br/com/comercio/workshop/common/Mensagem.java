package br.com.comercio.workshop.common;

import com.fasterxml.jackson.annotation.JsonProperty;
import org.eclipse.microprofile.openapi.annotations.enums.SchemaType;
import org.eclipse.microprofile.openapi.annotations.media.Schema;

import java.util.Objects;

public class Mensagem {

	@Schema(
			description = "Código de retorno",
			example = "1",
			implementation = String.class,
			type = SchemaType.INTEGER
			)
	@JsonProperty(value = "retorno", index = 1)
	Integer retorno;

	@Schema(
			description = "Mensagem de erro",
			example = "Dados requeridos não informados.",
			implementation = String.class,
			type = SchemaType.STRING
			)
	@JsonProperty(value = "mensagem", index = 2)
	String message;

	public Mensagem() {
	}

	public Mensagem(Integer retorno, String mensagem) {
		this.retorno = retorno;
		this.message = mensagem;
	}

	public Integer getRetorno() {
		return retorno;
	}

	public void setRetorno(Integer retorno) {
		this.retorno = retorno;
	}

	public String getMessage() {
		return message;
	}

	public void setMessage(String message) {
		this.message = message;
	}

	@Override
	public boolean equals(Object o) {
		if (this == o) return true;
		if (!(o instanceof Mensagem)) return false;
		Mensagem mensagem = (Mensagem) o;
		return Objects.equals(retorno, mensagem.retorno) &&
				Objects.equals(message, mensagem.message);
	}

	@Override
	public int hashCode() {
		return Objects.hash(retorno, message);
	}
}
