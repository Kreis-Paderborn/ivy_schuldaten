package rest.schuldaten;

import modell.data.ContactPerson;
import modell.data.SchoolBoard;
import modell.join.SchoolBoard_ContactPerson;
import rest.helper.KpbResource;
import rest.helper.ErrorResponse;

import javax.ws.rs.Path;
import javax.ws.rs.GET;
import javax.ws.rs.POST;
import javax.ws.rs.DELETE;
import javax.ws.rs.Produces;
import javax.ws.rs.Consumes;
import javax.ws.rs.core.Response;

import DTO.join.sbcpDTO;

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


@Tag(name = "SchoolBoard_ContactPersons", description = "Endpoints to CRUD school boards.")
@Path("/SchoolBoard_ContactPersons")
public class SchoolBoard_ContactPersonsResource extends KpbResource {

	@GET
	@Path("/")
	@Operation(summary = "Retrieve all school boards", description = "Retrieve all school boards saved on axon ivy side.")
	@ApiResponses(value = { @ApiResponse(responseCode = "200", description = "Success", content = {
			@Content(mediaType = "application/json", array = @ArraySchema(schema = @Schema(implementation = SchoolBoard_ContactPerson.class))) }),
			@ApiResponse(responseCode = "204", description = "Success: Empty result"),
			@ApiResponse(responseCode = "500", description = "Unexpected error", content = {
					@Content(mediaType = "application/json", schema = @Schema(implementation = ErrorResponse.class)) }) })
	@Produces(MediaType.APPLICATION_JSON)
	@PermitAll
	public Response get(

	) {

		try {
			@SuppressWarnings("unchecked")
			List<SchoolBoard_ContactPerson> result = SubProcessCall.withPath("DAO/Join/sbcpDao")
					.withStartName("getAll").call().get("daoSbCpList", List.class);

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
	@Operation(summary = "Delete all school boards", description = "Delete all school boards saved on axon ivy side.")
	@ApiResponses(value = { @ApiResponse(responseCode = "200", description = "Success"),
			@ApiResponse(responseCode = "400", description = "List of errors", content = {
					@Content(mediaType = "application/json", array = @ArraySchema(schema = @Schema(implementation = ErrorResponse.class))) }) })
	@Produces(MediaType.APPLICATION_JSON)
	@PermitAll
	public Response delete(

	) {
		try {
			SubProcessCall.withPath("DAO/Join/sbcpDao").withStartName("deleteAll").call();

			// Log result for debugging
			return buildResponseForSuccessWithMessage("Successful deleted all school boards.");
		} catch (IvyRuntimeException e) {
			return buildResponseFromBpmError(e);
		}
	}

	@POST
	@Path("/")
	@Operation(summary = "Add list of school boards", description = "Add all school boards from List and save on axon ivy side.")
	@Consumes(MediaType.APPLICATION_JSON)
	@PermitAll
	public Response post(List<sbcpDTO> SchoolBoard_ContactPersonDTOList

	) {
	try {
		List<SchoolBoard_ContactPerson> SchoolBoard_ContactPersonList = new List<SchoolBoard_ContactPerson>();
		for(sbcpDTO sbcpDTO : SchoolBoard_ContactPersonDTOList) {

			SchoolBoard sb = SubProcessCall.withPath("DAO/Data/sbDao").withStartName("getBy").withParam("traeger_nr",(Integer) sbcpDTO.getTraeger_nr()).call().first(SchoolBoard.class);
			ContactPerson cp = null;
			if (sbcpDTO.getAnsp_id()==null) {
				cp = null;
			}else {
				cp = SubProcessCall.withPath("DAO/Data/cpDao").withStartName("getByAnsprechID").withParam("daoAnsprechID",(String) sbcpDTO.getAnsp_id()).call().first(ContactPerson.class);
			}
			SchoolBoard_ContactPerson sbcp = new SchoolBoard_ContactPerson();
			sbcp.setTraeger_nr(sb);
			sbcp.setAnsp_id(cp);
			sbcp.setE_mail_t(sbcpDTO.getE_mail_t());
			sbcp.setTeilnam_ak(sbcpDTO.getTeilnam_ak());
			sbcp.setX_erf_am(sbcpDTO.getX_erf_am());
			sbcp.setX_erf_von(sbcpDTO.getX_erf_von());
			sbcp.setX_ff_am(sbcpDTO.getX_ff_am());
			sbcp.setX_ff_von(sbcpDTO.getX_ff_von());
			SchoolBoard_ContactPersonList.add(sbcp);
		}
		SubProcessCall.withPath("DAO/Join/sbcpDao").withStartName("bulkAdd").call(SchoolBoard_ContactPersonList);
		// Log result for debugging
		return buildResponseForSuccessWithMessage("Successful added all school boards.");
	} catch (IvyRuntimeException e) {
		return buildResponseFromBpmError(e);
	}

}
}



