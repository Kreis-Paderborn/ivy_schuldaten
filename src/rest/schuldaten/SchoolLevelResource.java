package rest.schuldaten;

import modell.data.SchoolLevel;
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


@Tag(name = "SchoolLevels", description = "Endpoints to CRUD school levels.")
@Path("/SchoolLevels")
public class SchoolLevelResource extends KpbResource {

	@GET
	@Path("/")
	@Operation(summary = "Retrieve all school levels", description = "Retrieve all school levels saved on axon ivy side.")
	@ApiResponses(value = { @ApiResponse(responseCode = "200", description = "Success", content = {
			@Content(mediaType = "application/json", array = @ArraySchema(schema = @Schema(implementation = SchoolLevel.class))) }),
			@ApiResponse(responseCode = "204", description = "Success: Empty result"),
			@ApiResponse(responseCode = "500", description = "Unexpected error", content = {
					@Content(mediaType = "application/json", schema = @Schema(implementation = ErrorResponse.class)) }) })
	@Produces(MediaType.APPLICATION_JSON)
	@PermitAll
	public Response get(

	) {

		try {
			@SuppressWarnings("unchecked")
			List<SchoolLevel> result = SubProcessCall.withPath("DAO/Data/slDao")
					.withStartName("getAll").call().get("daoSlList", List.class);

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
	@Operation(summary = "Delete all school levels", description = "Delete all school levels saved on axon ivy side.")
	@ApiResponses(value = { @ApiResponse(responseCode = "200", description = "Success"),
			@ApiResponse(responseCode = "400", description = "List of errors", content = {
					@Content(mediaType = "application/json", array = @ArraySchema(schema = @Schema(implementation = ErrorResponse.class))) }) })
	@Produces(MediaType.APPLICATION_JSON)
	@PermitAll
	public Response delete(

	) {
		try {
			SubProcessCall.withPath("DAO/Data/slDao").withStartName("deleteAll").call();

			// Log result for debugging
			return buildResponseForSuccessWithMessage("Successful deleted all school levels.");
		} catch (IvyRuntimeException e) {
			return buildResponseFromBpmError(e);
		}
	}

	@POST
	@Path("/")
	@Operation(summary = "Add list of school levels", description = "Add all school levels from List and save on axon ivy side.")
	@Consumes(MediaType.APPLICATION_JSON)
	@PermitAll
	public Response post(List<SchoolLevel> SchoolLevelList

	) {

		try {
		SubProcessCall.withPath("DAO/Data/slDao").withStartName("bulkAdd").call(SchoolLevelList);
		// Log result for debugging
		return buildResponseForSuccessWithMessage("Successful added all school levels.");
	} catch (IvyRuntimeException e) {
		return buildResponseFromBpmError(e);
	}

	}

}

