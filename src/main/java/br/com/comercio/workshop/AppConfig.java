package br.com.comercio.workshop;

import br.com.comercio.workshop.common.ApiError;
import org.eclipse.microprofile.openapi.annotations.Components;
import org.eclipse.microprofile.openapi.annotations.OpenAPIDefinition;
import org.eclipse.microprofile.openapi.annotations.enums.SchemaType;
import org.eclipse.microprofile.openapi.annotations.info.Contact;
import org.eclipse.microprofile.openapi.annotations.info.Info;
import org.eclipse.microprofile.openapi.annotations.media.Content;
import org.eclipse.microprofile.openapi.annotations.media.Schema;
import org.eclipse.microprofile.openapi.annotations.responses.APIResponse;
import org.eclipse.microprofile.openapi.annotations.servers.Server;

import javax.ws.rs.ApplicationPath;
import javax.ws.rs.core.Application;

import static javax.ws.rs.core.MediaType.APPLICATION_JSON;

@OpenAPIDefinition(
        servers = {
                @Server(url = "", description = "Servidor Desenvolvimento"),
                @Server(url = "", description = "Servidor Homologação")
        },
        info = @Info(
                title = "Workshop API",
                version = "1.0.0",
                description = "API para acompanhar os Ativos de um Investidor",
                contact = @Contact(
                        name = "User"
                )
        ),
        components = @Components(
                responses = {
                        @APIResponse(
                                name = "noContent",
                                responseCode = "204",
                                description = "Sem conteúdo",
                                content = @Content(mediaType = APPLICATION_JSON)
                        ),
                        @APIResponse(
                                name = "badRequest",
                                responseCode = "400",
                                description = "Requisição inválida",
                                content = @Content(mediaType = APPLICATION_JSON, schema = @Schema(ref = "apiError"))
                        ),
                        @APIResponse(
                                name = "unprocessableEntity",
                                responseCode = "422",
                                description = "Erro negocial",
                                content = @Content(mediaType = APPLICATION_JSON, schema = @Schema(ref = "apiError"))
                        ),
                        @APIResponse(
                                name = "forbidden",
                                responseCode = "403",
                                description = "Requisição inválida",
                                content = @Content(mediaType = APPLICATION_JSON, schema = @Schema(ref = "apiError"))
                        ),
                        @APIResponse(
                                name = "notAuthorized",
                                responseCode = "401",
                                description = "Não autorizado"
                        ),
                        @APIResponse(
                                name = "notFound",
                                responseCode = "404",
                                description = "Objeto não encontrado",
                                content = @Content(mediaType = APPLICATION_JSON, schema = @Schema(ref = "apiError"))
                        ),
                        @APIResponse(
                                name = "internalError",
                                responseCode = "500",
                                description = "Erro interno",
                                content = @Content(mediaType = APPLICATION_JSON, schema = @Schema(ref = "apiError"))
                        ),
                        @APIResponse(
                                name = "serviceUnavailable",
                                responseCode = "503",
                                description = "Service Unavailable",
                                content = @Content(mediaType = APPLICATION_JSON, schema = @Schema(ref = "apiError"))
                        )
                },
                schemas = {
                        @Schema(
                                description = "Objeto retorno em caso de erros na requisição",
                                name = "apiError",
                                type = SchemaType.OBJECT,
                                implementation = ApiError.class
                        )
                }
        )
)

@ApplicationPath("/v1")
public class AppConfig extends Application {

}
