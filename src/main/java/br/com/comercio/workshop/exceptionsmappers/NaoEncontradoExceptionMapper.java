package br.com.comercio.workshop.exceptionsmappers;

import br.com.comercio.workshop.exceptions.NaoEncontradoException;

import javax.ws.rs.core.Response;
import javax.ws.rs.ext.ExceptionMapper;
import javax.ws.rs.ext.Provider;

import static br.com.comercio.workshop.common.ApiResponse.notFound;

@Provider
public class NaoEncontradoExceptionMapper implements ExceptionMapper<NaoEncontradoException> {

	@Override
	public Response toResponse(NaoEncontradoException exception) {
		return notFound(exception.getMessage());
	}

}
