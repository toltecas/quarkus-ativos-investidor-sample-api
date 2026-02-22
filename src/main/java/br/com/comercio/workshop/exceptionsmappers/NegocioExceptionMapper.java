package br.com.comercio.workshop.exceptionsmappers;


import br.com.comercio.workshop.exceptions.NegocioException;

import javax.ws.rs.core.Response;
import javax.ws.rs.ext.ExceptionMapper;
import javax.ws.rs.ext.Provider;

import static br.com.comercio.workshop.common.ApiResponse.unprocessableEntity;

@Provider
public class NegocioExceptionMapper implements ExceptionMapper<NegocioException> {

	@Override
	public Response toResponse(NegocioException exception) {
		return unprocessableEntity(exception.getMensagem());
	}

}
