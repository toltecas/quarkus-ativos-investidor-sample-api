package br.com.comercio.workshop.resources;

import br.com.comercio.workshop.common.ApiResponse;
import br.com.comercio.workshop.common.ApiError;
import org.junit.jupiter.api.Test;

import javax.ws.rs.core.Response;
import javax.ws.rs.core.UriBuilder;
import javax.ws.rs.core.UriInfo;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

class ApiResponseTest {

    private static final String MEDIA_TYPE = "application/json";

    @Test
    void testOk() {
        String entity = "Success";
        Response response = ApiResponse.ok(entity);

        assertEquals(Response.Status.OK.getStatusCode(), response.getStatus());
        assertEquals(entity, response.getEntity());
        assertEquals(MEDIA_TYPE, response.getMediaType().toString());
    }

    @Test
    void testCreated() {
        String entity = "123";
        UriInfo uriInfo = mock(UriInfo.class);
        UriBuilder uriBuilder = mock(UriBuilder.class);

        when(uriInfo.getAbsolutePathBuilder()).thenReturn(uriBuilder);
        when(uriBuilder.path(entity)).thenReturn(uriBuilder);
        when(uriBuilder.build()).thenReturn(null);

        Response response = ApiResponse.created(entity, uriInfo);

        assertEquals(Response.Status.CREATED.getStatusCode(), response.getStatus());
        verify(uriInfo).getAbsolutePathBuilder();
        verify(uriBuilder).path(entity);
        verify(uriBuilder).build();
    }

    @Test
    void testToResponse() {
        String entity = "Custom Entity";
        Response response = ApiResponse.toResponse(Response.Status.ACCEPTED, entity);

        assertEquals(Response.Status.ACCEPTED.getStatusCode(), response.getStatus());
        assertEquals(entity, response.getEntity());
        assertEquals(MEDIA_TYPE, response.getMediaType().toString());
    }

    @Test
    void testBadRequest() {
        String error = "Invalid input";
        Response response = ApiResponse.badRequest(error);

        assertEquals(Response.Status.BAD_REQUEST.getStatusCode(), response.getStatus());
        assertEquals(error, response.getEntity());
        assertEquals(MEDIA_TYPE, response.getMediaType().toString());
    }

    @Test
    void testUnprocessableEntity() {
        String error = "Business Error";
        Response response = ApiResponse.unprocessableEntity(error);

        assertEquals(422, response.getStatus());
        assertEquals(error, response.getEntity());
        assertEquals(MEDIA_TYPE, response.getMediaType().toString());
    }

    @Test
    void testNotFound() {
        String message = "Resource not found";
        Response response = ApiResponse.notFound(message);

        assertEquals(Response.Status.NOT_FOUND.getStatusCode(), response.getStatus());
        assertTrue(response.getEntity() instanceof ApiError);
        ApiError error = (ApiError) response.getEntity();
        assertEquals(404, error.getCodigo());
        assertEquals(message, error.getDescricao());
        assertEquals("Verifique a URL ou o recurso solicitado.", error.getOrientacao());
    }

    @Test
    void testNoContent() {
        Response response = ApiResponse.noContent();

        assertEquals(Response.Status.NO_CONTENT.getStatusCode(), response.getStatus());
        assertNull(response.getEntity());
    }

    @Test
    void testUnavailable() {
        String error = "Service unavailable";
        Response response = ApiResponse.unavailable(error);

        assertEquals(Response.Status.SERVICE_UNAVAILABLE.getStatusCode(), response.getStatus());
        assertEquals(error, response.getEntity());
        assertEquals(MEDIA_TYPE, response.getMediaType().toString());
    }

    @Test
    void testUnauthorized() {
        String message = "Unauthorized access";
        Response response = ApiResponse.unauthorized(message);

        assertEquals(Response.Status.UNAUTHORIZED.getStatusCode(), response.getStatus());
        assertTrue(response.getEntity() instanceof ApiError);
        ApiError error = (ApiError) response.getEntity();
        assertEquals(401, error.getCodigo());
        assertEquals(message, error.getDescricao());
        assertEquals("Autentique-se para continuar.", error.getOrientacao());
    }

    @Test
    void testForbidden() {
        String message = "Access forbidden";
        Response response = ApiResponse.forbidden(message);

        assertEquals(Response.Status.FORBIDDEN.getStatusCode(), response.getStatus());
        assertTrue(response.getEntity() instanceof ApiError);
        ApiError error = (ApiError) response.getEntity();
        assertEquals(403, error.getCodigo());
        assertEquals(message, error.getDescricao());
        assertEquals("Acesso negado.", error.getOrientacao());
    }

    @Test
    void testInternalError() {
        String error = "Server error";
        Response response = ApiResponse.internalError(error);

        assertEquals(Response.Status.INTERNAL_SERVER_ERROR.getStatusCode(), response.getStatus());
        assertEquals(error, response.getEntity());
        assertEquals(MEDIA_TYPE, response.getMediaType().toString());
    }
}
