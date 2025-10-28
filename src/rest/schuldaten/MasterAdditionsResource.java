package rest.schuldaten;

import modell.data.MasterAddition;
import rest.helper.KpbResource;
import rest.helper.ErrorResponse;

import javax.ws.rs.Path;
import javax.ws.rs.GET;
import javax.ws.rs.POST;
import javax.ws.rs.DELETE;
import javax.ws.rs.Produces;
import javax.ws.rs.Consumes;
import javax.ws.rs.core.Response;
import javax.ws.rs.core.MediaType;

import ch.ivyteam.ivy.process.call.SubProcessCall;
import ch.ivyteam.ivy.scripting.objects.List;
import ch.ivyteam.util.IvyRuntimeException;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.responses.ApiResponses;
import io.swagger.v3.oas.annotations.media.Content;
import io.swagger.v3.oas.annotations.media.Schema;
import io.swagger.v3.oas.annotations.media.ArraySchema;

import javax.annotation.security.PermitAll;


@Tag(name = "MasterAdditions", description = "Endpoints to CRUD master additions.")
@Path("/MasterAdditions")
public class MasterAdditionsResource extends KpbResource {

	@GET
	@Path("/")
	@Operation(summary = "Retrieve all master additions", description = "Retrieve all master additions saved on axon ivy side.")
	@ApiResponses(value = { @ApiResponse(responseCode = "200", description = "Success", content = {
			@Content(mediaType = "application/json", array = @ArraySchema(schema = @Schema(implementation = MasterAddition.class))) }),
			@ApiResponse(responseCode = "204", description = "Success: Empty result"),
			@ApiResponse(responseCode = "500", description = "Unexpected error", content = {
					@Content(mediaType = "application/json", schema = @Schema(implementation = ErrorResponse.class)) }) })
	@Produces(MediaType.APPLICATION_JSON)
	@PermitAll
	public Response get(

	) {

		try {
			@SuppressWarnings("unchecked")
			List<MasterAddition> result = SubProcessCall.withPath("DAO/Data/maDao")
					.withStartName("getAll").call().get("daoMaList", List.class);

			if (result.size() > 0) {
				return Response.ok(result).build();
			} else {
				return Response.status(204).build();
			}
		} catch (IvyRuntimeException e) {
			return buildResponseFromBpmError(e);
		}
	}


	@DELETE
	@Path("/")
	@Operation(summary = "Delete all master additions", description = "Delete all master additions saved on axon ivy side.")
	@ApiResponses(value = { @ApiResponse(responseCode = "200", description = "Success"),
			@ApiResponse(responseCode = "400", description = "List of errors", content = {
					@Content(mediaType = "application/json", array = @ArraySchema(schema = @Schema(implementation = ErrorResponse.class))) }) })
	@Produces(MediaType.APPLICATION_JSON)
	@PermitAll
	public Response delete(

	) {
		try {
			SubProcessCall.withPath("DAO/Data/maDao").withStartName("deleteAll").call();

			// Log result for debugging
			return buildResponseForSuccessWithMessage("Successful deleted all master additions.");
		} catch (IvyRuntimeException e) {
			return buildResponseFromBpmError(e);
		}
	}

	@POST
	@Path("/")
	@Operation(summary = "Add list of master additions", description = "Add all master additions from List and save on axon ivy side.")
	@Consumes(MediaType.APPLICATION_JSON)
	@PermitAll
	public Response post(List<MasterAddition> MasterAdditionList

	) {

		try {
		SubProcessCall.withPath("DAO/Data/maDao").withStartName("bulkAdd").call(MasterAdditionList);
		// Log result for debugging
		return buildResponseForSuccessWithMessage("Successful added all master additions.");
	} catch (IvyRuntimeException e) {
		return buildResponseFromBpmError(e);
	}

	}

}

