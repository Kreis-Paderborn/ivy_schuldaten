package rest.schuldaten;

import modell.data.SchoolLevel;
import modell.data.SchoolMaster;
import modell.join.SchoolMaster_SchoolLevel;
import rest.helper.KpbResource;
import rest.helper.ErrorResponse;

import javax.ws.rs.Path;
import javax.ws.rs.GET;
import javax.ws.rs.POST;
import javax.ws.rs.DELETE;
import javax.ws.rs.Produces;
import javax.ws.rs.Consumes;
import javax.ws.rs.core.Response;

import DTO.join.smslDTO;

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


@Tag(name = "SchoolMaster_SchoolLevels", description = "Endpoints to CRUD school masters.")
@Path("/SchoolMaster_SchoolLevels")
public class SchoolMaster_SchoolLevelsResource extends KpbResource {

	@GET
	@Path("/")
	@Operation(summary = "Retrieve all school masters", description = "Retrieve all school masters saved on axon ivy side.")
	@ApiResponses(value = { @ApiResponse(responseCode = "200", description = "Success", content = {
			@Content(mediaType = "application/json", array = @ArraySchema(schema = @Schema(implementation = SchoolMaster_SchoolLevel.class))) }),
			@ApiResponse(responseCode = "204", description = "Success: Empty result"),
			@ApiResponse(responseCode = "500", description = "Unexpected error", content = {
					@Content(mediaType = "application/json", schema = @Schema(implementation = ErrorResponse.class)) }) })
	@Produces(MediaType.APPLICATION_JSON)
	@PermitAll
	public Response get(

	) {

		try {
			@SuppressWarnings("unchecked")
			List<SchoolMaster_SchoolLevel> result = SubProcessCall.withPath("DAO/Join/smslDao")
					.withStartName("getAll").call().get("daoSmSlList", List.class);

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
	@Operation(summary = "Delete all school masters", description = "Delete all school masters saved on axon ivy side.")
	@ApiResponses(value = { @ApiResponse(responseCode = "200", description = "Success"),
			@ApiResponse(responseCode = "400", description = "List of errors", content = {
					@Content(mediaType = "application/json", array = @ArraySchema(schema = @Schema(implementation = ErrorResponse.class))) }) })
	@Produces(MediaType.APPLICATION_JSON)
	@PermitAll
	public Response delete(

	) {
		try {
			SubProcessCall.withPath("DAO/Join/smslDao").withStartName("deleteAll").call();

			// Log result for debugging
			return buildResponseForSuccessWithMessage("Successful deleted all school masters.");
		} catch (IvyRuntimeException e) {
			return buildResponseFromBpmError(e);
		}
	}

	@POST
	@Path("/")
	@Operation(summary = "Add list of school masters", description = "Add all school masters from List and save on axon ivy side.")
	@Consumes(MediaType.APPLICATION_JSON)
	@PermitAll
	public Response post(List<smslDTO> SchoolMaster_SchoolLevelDTOList

	) {
	try {
		List<SchoolMaster_SchoolLevel> SchoolMaster_SchoolLevelList = new List<SchoolMaster_SchoolLevel>();
		for(smslDTO smslDto : SchoolMaster_SchoolLevelDTOList) {
			SchoolMaster sm = SubProcessCall.withPath("DAO/Data/smDao").withStartName("getBy").withParam("schul_nr",(Integer) smslDto.getSchul_nr()).call().first(SchoolMaster.class);
			SchoolLevel sl = SubProcessCall.withPath("DAO/Data/slDao").withStartName("getBy").withParam("daoStufe_schl",(String) smslDto.getStufe_schl()).call().first(SchoolLevel.class);
			SchoolMaster_SchoolLevel smsl = new SchoolMaster_SchoolLevel();
			smsl.setSchul_nr(sm);
			smsl.setStufe_schl(sl);
			smsl.setX_erf_am(smslDto.getX_erf_am());
			smsl.setX_erf_von(smslDto.getX_erf_von());
			smsl.setX_ff_am(smslDto.getX_ff_am());
			smsl.setX_ff_von(smslDto.getX_ff_von());
			SchoolMaster_SchoolLevelList.add(smsl);
		}
		
		SubProcessCall.withPath("DAO/Join/smslDao").withStartName("bulkAdd").call(SchoolMaster_SchoolLevelList);
		// Log result for debugging
		return buildResponseForSuccessWithMessage("Successful added all school masters.");
	} catch (IvyRuntimeException e) {
		return buildResponseFromBpmError(e);
	}

	}

}

