package br.com.comercio.workshop.resources;

import br.com.comercio.workshop.entities.Investidor;
import br.com.comercio.workshop.entities.dto.AssetDTO;
import br.com.comercio.workshop.services.ApropriacaoAtivoService;
import org.eclipse.microprofile.openapi.annotations.Operation;
import org.eclipse.microprofile.openapi.annotations.media.Content;
import org.eclipse.microprofile.openapi.annotations.media.Schema;
import org.eclipse.microprofile.openapi.annotations.parameters.RequestBody;
import org.eclipse.microprofile.openapi.annotations.tags.Tag;

import javax.inject.Inject;
import javax.transaction.Transactional;
import javax.validation.Valid;
import javax.ws.rs.Consumes;
import javax.ws.rs.POST;
import javax.ws.rs.Path;
import javax.ws.rs.Produces;
import javax.ws.rs.core.*;

import org.jboss.logging.Logger;

@Path("/api/workshop")
@Produces(MediaType.APPLICATION_JSON)
@Consumes(MediaType.APPLICATION_JSON)
@Tag(name = "Endpoint Apropriacao Ativos ")
public class ApropriacaoAtivoResource {

    @Inject
    Logger LOGGER;

    @Inject
    ApropriacaoAtivoService servico;

    @Operation(summary = "Insere Investidor e Seus Ativos")
    //@APIResponse(responseCode = "201", description = "Investidor e Ativos Criados", content = @Content(mediaType = MediaType.APPLICATION_JSON, schema = @Schema(implementation = URI.class)))
    //@Counted(name = "contador", description = "Conta quantas vezes esse metodo foi chamado")
    //@Timed(name = "tempo", description = "Marca quanto tempo leva-se para chamar esse metodo", unit = MetricUnits.MILLISECONDS)
    @POST
    @Path("/ativos")
    @Transactional(Transactional.TxType.SUPPORTS)
    //@Authenticated
    public Response apropriar(@RequestBody(required = true, content = @Content(mediaType = MediaType.APPLICATION_JSON, schema = @Schema(implementation = AssetDTO.class))) @Valid AssetDTO ativoDTO, @Context UriInfo uriInfo) {

        ativoDTO = servico.apropriarAtivos(ativoDTO);
        UriBuilder builder = uriInfo.getAbsolutePathBuilder().path(ativoDTO.getDocument());

        LOGGER.debug("Ativos apropriados URI " + builder.build().toString());
        return Response.created(builder.build()).build();
    }

}
