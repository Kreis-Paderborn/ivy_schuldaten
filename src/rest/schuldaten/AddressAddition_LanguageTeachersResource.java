package rest.schuldaten;

import modell.data.AddressAddition;
import modell.data.ContactPerson;
import modell.join.AddressAddition_LanguageTeacher;
import rest.helper.KpbResource;
import rest.helper.ErrorResponse;

import javax.ws.rs.Path;
import javax.ws.rs.GET;
import javax.ws.rs.POST;
import javax.ws.rs.DELETE;
import javax.ws.rs.Produces;
import javax.ws.rs.Consumes;
import javax.ws.rs.core.Response;

import DTO.join.aaltDTO;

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


@Tag(name = "AddressAddition_LanguageTeachers", description = "Endpoints to CRUD address additions.")
@Path("/AddressAddition_LanguageTeachers")
public class AddressAddition_LanguageTeachersResource extends KpbResource {

	@GET
	@Path("/")
	@Operation(summary = "Retrieve all address additions", description = "Retrieve all address additions saved on axon ivy side.")
	@ApiResponses(value = { @ApiResponse(responseCode = "200", description = "Success", content = {
			@Content(mediaType = "application/json", array = @ArraySchema(schema = @Schema(implementation = AddressAddition_LanguageTeacher.class))) }),
			@ApiResponse(responseCode = "204", description = "Success: Empty result"),
			@ApiResponse(responseCode = "500", description = "Unexpected error", content = {
					@Content(mediaType = "application/json", schema = @Schema(implementation = ErrorResponse.class)) }) })
	@Produces(MediaType.APPLICATION_JSON)
	@PermitAll
	public Response get(

	) {

		try {
			@SuppressWarnings("unchecked")
			List<AddressAddition_LanguageTeacher> result = SubProcessCall.withPath("DAO/Join/aaltDao")
					.withStartName("getAll").call().get("daoAaLtList", List.class);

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
	@Operation(summary = "Delete all address additions", description = "Delete all address additions saved on axon ivy side.")
	@ApiResponses(value = { @ApiResponse(responseCode = "200", description = "Success"),
			@ApiResponse(responseCode = "400", description = "List of errors", content = {
					@Content(mediaType = "application/json", array = @ArraySchema(schema = @Schema(implementation = ErrorResponse.class))) }) })
	@Produces(MediaType.APPLICATION_JSON)
	@PermitAll
	public Response delete(

	) {
		try {
			SubProcessCall.withPath("DAO/Join/aaltDao").withStartName("deleteAll").call();

			// Log result for debugging
			return buildResponseForSuccessWithMessage("Successful deleted all address additions.");
		} catch (IvyRuntimeException e) {
			return buildResponseFromBpmError(e);
		}
	}

	@POST
	@Path("/")
	@Operation(summary = "Add list of address additions", description = "Add all address additions from List and save on axon ivy side.")
	@Consumes(MediaType.APPLICATION_JSON)
	@PermitAll
	public Response post(List<aaltDTO> AddressAddition_LanguageTeacherDTOList

	) {

		try {
			List<AddressAddition_LanguageTeacher> AddressAddition_LanguageTeacherList = new List<AddressAddition_LanguageTeacher>();
			for(aaltDTO aaltDTO : AddressAddition_LanguageTeacherDTOList) {
				AddressAddition aa = SubProcessCall.withPath("DAO/Data/aaDao").withStartName("getBy").withParam("adress_id",(String) aaltDTO.getAdress_id()).call().first(AddressAddition.class);
				ContactPerson cp = SubProcessCall.withPath("DAO/Data/cpDao").withStartName("getByAnsprechID").withParam("daoAnsprechID",(String) aaltDTO.getAnsp_id()).call().first(ContactPerson.class);
				AddressAddition_LanguageTeacher aalt = new AddressAddition_LanguageTeacher();
				aalt.setAdress_id(aa);
				aalt.setAnsp_id(cp);
				aalt.setSprache(aaltDTO.getSprache());
				aalt.setSt_sch_amt(aaltDTO.getSt_sch_amt());
				aalt.setSt_schule(aaltDTO.getSt_schule());
				aalt.setX_erf_am(aaltDTO.getX_erf_am());
				aalt.setX_erf_von(aaltDTO.getX_erf_von());
				aalt.setX_ff_am(aaltDTO.getX_ff_am());
				aalt.setX_ff_von(aaltDTO.getX_ff_von());
				AddressAddition_LanguageTeacherList.add(aalt);
			}
		SubProcessCall.withPath("DAO/Join/aaltDao").withStartName("bulkAdd").call(AddressAddition_LanguageTeacherList);
		// Log result for debugging
		return buildResponseForSuccessWithMessage("Successful added all address additions.");
	} catch (IvyRuntimeException e) {
		return buildResponseFromBpmError(e);
	}

	}

}

