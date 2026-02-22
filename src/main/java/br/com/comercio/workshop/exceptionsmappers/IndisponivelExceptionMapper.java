package br.com.comercio.workshop.exceptionsmappers;

import br.com.comercio.workshop.common.ApiError;
import br.com.comercio.workshop.exceptions.IndisponivelException;

import javax.ws.rs.core.Response;
import javax.ws.rs.ext.ExceptionMapper;
import javax.ws.rs.ext.Provider;

import static br.com.comercio.workshop.common.ApiResponse.unavailable;
import static javax.ws.rs.core.Response.Status.SERVICE_UNAVAILABLE;

@Provider
public class IndisponivelExceptionMapper implements ExceptionMapper<IndisponivelException> {

	@Override
	public Response toResponse(IndisponivelException exception) {
		ApiError error = new ApiError(SERVICE_UNAVAILABLE.getStatusCode(), exception.getMessage(), "Tente novamente mais tarde");
		return unavailable(error);
	}

}
