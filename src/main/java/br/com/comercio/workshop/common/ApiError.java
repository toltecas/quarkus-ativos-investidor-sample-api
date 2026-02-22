package br.com.comercio.workshop.common;

import org.eclipse.microprofile.openapi.annotations.media.Schema;

public class ApiError {

	@Schema(description = "Código do erro", example = "404")
	private int codigo;

	@Schema(description = "Descrição do erro", example = "Recurso não encontrado")
	private String descricao;

	@Schema(description = "Orientação para o usuário", example = "Verifique a URL ou o recurso solicitado.")
	private String orientacao;

	public ApiError(int codigo, String descricao, String orientacao) {
		this.codigo = codigo;
		this.descricao = descricao;
		this.orientacao = orientacao;
	}

	public int getCodigo() {
		return codigo;
	}

	public void setCodigo(int codigo) {
		this.codigo = codigo;
	}

	public String getDescricao() {
		return descricao;
	}

	public void setDescricao(String descricao) {
		this.descricao = descricao;
	}

	public String getOrientacao() {
		return orientacao;
	}

	public void setOrientacao(String orientacao) {
		this.orientacao = orientacao;
	}
}
