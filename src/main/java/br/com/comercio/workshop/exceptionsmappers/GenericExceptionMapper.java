package br.com.comercio.workshop.exceptionsmappers;

import br.com.comercio.workshop.common.ApiError;

import javax.ws.rs.core.Response;
import javax.ws.rs.ext.ExceptionMapper;
import javax.ws.rs.ext.Provider;

import static br.com.comercio.workshop.common.ApiResponse.internalError;
import static javax.ws.rs.core.Response.Status.INTERNAL_SERVER_ERROR;

@Provider
public class GenericExceptionMapper implements ExceptionMapper<Exception> {

	@Override
	public Response toResponse(Exception exception) {
		ApiError error = new ApiError(INTERNAL_SERVER_ERROR.getStatusCode(), exception.getMessage(), "");
		return internalError(error);
	}

}
