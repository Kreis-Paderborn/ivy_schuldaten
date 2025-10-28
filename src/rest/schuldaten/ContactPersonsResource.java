package rest.schuldaten;

import javax.annotation.security.PermitAll;
import javax.annotation.security.RolesAllowed;

import rest.helper.KpbResource;
import rest.helper.ErrorResponse;

import javax.ws.rs.*;
import javax.ws.rs.core.Response;
import javax.ws.rs.core.MediaType;

import DTO.ContactPersonDto;
import modell.data.ContactPerson;
import modell.data.SchoolMaster;
import ch.ivyteam.ivy.process.call.SubProcessCall;
import ch.ivyteam.ivy.scripting.objects.List;
import ch.ivyteam.util.IvyRuntimeException;
import io.swagger.v3.oas.annotations.*;
import io.swagger.v3.oas.annotations.tags.*;
import io.swagger.v3.oas.annotations.responses.*;
import io.swagger.v3.oas.annotations.media.Content;
import io.swagger.v3.oas.annotations.media.Schema;
import io.swagger.v3.oas.annotations.media.ArraySchema;

@Tag(name = "ContactPersons", description = "Endpoints to CRUD contact persons.")
@Path("/ContactPersons")
public class ContactPersonsResource extends KpbResource {

//	@GET
//	@Path("/")
//	@Operation(summary = "Retrieve all contact persons", description = "Retrieve all contact persons saved on axon ivy side.")
//	@ApiResponses(value = { @ApiResponse(responseCode = "200", description = "Success", content = {
//			@Content(mediaType = "application/json", array = @ArraySchema(schema = @Schema(implementation = ContactPersonDto.class))) }),
//			@ApiResponse(responseCode = "204", description = "Success: Empty result"),
//			@ApiResponse(responseCode = "500", description = "Unexpected error", content = {
//					@Content(mediaType = "application/json", schema = @Schema(implementation = ErrorResponse.class)) }) })
//	@Produces(MediaType.APPLICATION_JSON)
//	@PermitAll
//	public Response get(
//
//	) {
//
//		try {
//			@SuppressWarnings("unchecked")
//			List<ContactPerson> result = SubProcessCall.withPath("DAO/Data/cpDao")
//					.withStartName("getAll").call().get("daoCpList", List.class);
//
//			if (result.size() > 0) {
//				return Response.ok(ContactPersonsResource.bulkModelToTransferObject(result)).build();
//			} else {
//				return Response.status(204).build();
//			}
//		} catch (IvyRuntimeException e) {
//			return buildResponseFromBpmError(e);
//		}
//	}
//
//	@GET
//	@Path("/{AnsprechID}")
//	@Operation(summary = "Retrieve a contact person by identifier.", description = "Give an identifier and retrieve a contact person saved on axon ivy side.")
//	@ApiResponses(value = {
//			@ApiResponse(responseCode = "200", description = "Success", content = {
//					@Content(mediaType = "application/json", schema = @Schema(implementation = ContactPerson.class)) }),
//			@ApiResponse(responseCode = "404", description = "Error: Contact person not found"),
//			@ApiResponse(responseCode = "500", description = "Unexpected error", content = {
//					@Content(mediaType = "application/json", schema = @Schema(implementation = ErrorResponse.class)) }) })
//	@Produces(MediaType.APPLICATION_JSON)
//	@PermitAll
//	public Response get(
//			@Parameter(description = "The identifier to find the contact person to delete") @PathParam("AnsprechID") String ansprechId
//
//	) {
//		ContactPerson result;
//		try {
//			result = SubProcessCall.withPath("DAO/Data/cpDao").withStartName("getByAnsprechID")
//					.call(ansprechId).get("daoCp", ContactPerson.class);
//		} catch (IvyRuntimeException e) {
//			return buildResponseFromBpmError(e);
//		}
//
//		// Log result for debugging
//		return Response.ok(result).build();
//	}
//
//	@DELETE
//	@Path("/{AnsprechID}")
//	@Operation(summary = "Delete a contact person by identifier.", description = "Give an identifier and delete a contact person saved on axon ivy side.")
//	@ApiResponses(value = { @ApiResponse(responseCode = "200", description = "Success"),
//			@ApiResponse(responseCode = "404", description = "Error: Contact person not found"),
//			@ApiResponse(responseCode = "400", description = "Error: Contact person in use"),
//			@ApiResponse(responseCode = "500", description = "Unexpected error", content = {
//					@Content(mediaType = "application/json", schema = @Schema(implementation = ErrorResponse.class)) }) })
//	@Produces(MediaType.APPLICATION_JSON)
//	@PermitAll
//	public Response delete(
//			@Parameter(description = "The identifier to find the contact person to delete") @PathParam("AnsprechID") String ansprechId
//
//	) {
//
//		try {
//
//			SubProcessCall.withPath("Ansprechpersonen/ContactPersonDao").withStartName("deleteByAnsprechID")
//					.call(ansprechId);
//
//		} catch (IvyRuntimeException e) {
//			return buildResponseFromBpmError(e);
//		}
//
//		// Log result for debugging
//		return buildResponseForSuccessWithMessage("Successful deleted record with id " + ansprechId);
//	}
	
	@GET
	@Path("/")
	@Operation(summary = "Retrieve all Contact Persons", description = "Retrieve all Contact Persons saved on axon ivy side.")
	@ApiResponses(value = { @ApiResponse(responseCode = "200", description = "Success", content = {
			@Content(mediaType = "application/json", array = @ArraySchema(schema = @Schema(implementation = SchoolMaster.class))) }),
			@ApiResponse(responseCode = "204", description = "Success: Empty result"),
			@ApiResponse(responseCode = "500", description = "Unexpected error", content = {
					@Content(mediaType = "application/json", schema = @Schema(implementation = ErrorResponse.class)) }) })
	@Produces(MediaType.APPLICATION_JSON)
	@RolesAllowed("2100_SD_REST")
	public Response get(

	) {

		try {
			@SuppressWarnings("unchecked")
			List<SchoolMaster> result = SubProcessCall.withPath("DAO/Data/cpDao")
					.withStartName("getAll").call().get("daoCpList", List.class);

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
	@Operation(summary = "Delete all contact persons", description = "Delete all contact persons saved on axon ivy side.")
	@ApiResponses(value = { @ApiResponse(responseCode = "200", description = "Success"),
			@ApiResponse(responseCode = "400", description = "List of errors", content = {
					@Content(mediaType = "application/json", array = @ArraySchema(schema = @Schema(implementation = ErrorResponse.class))) }) })
	@Produces(MediaType.APPLICATION_JSON)
	@PermitAll
	public Response delete(

	) {
		try {
			SubProcessCall.withPath("DAO/Data/cpDao").withStartName("deleteAll").call();

			// Log result for debugging
			return buildResponseForSuccessWithMessage("Successful deleted all contact persons.");
		} catch (IvyRuntimeException e) {
			return buildResponseFromBpmError(e);
		}
	}

	@POST
	@Path("/")
	@Operation(summary = "Add list of contact persons", description = "Add all contact persons from List and save on axon ivy side.")
	@Consumes(MediaType.APPLICATION_JSON)
	@PermitAll
	public void post(List<ContactPerson> contactPersonList

	) {

		SubProcessCall.withPath("DAO/Data/cpDao").withStartName("bulkAdd").call(contactPersonList);

		return;
	}

	private static List<ContactPersonDto> bulkModelToTransferObject(List<ContactPerson> modelList) {
		List<ContactPersonDto> dtoList = new List<ContactPersonDto>();

		for (ContactPerson model : modelList) {
			dtoList.add(modelToTransferObject(model));
		}
		return dtoList;
	}

	private static ContactPersonDto modelToTransferObject(ContactPerson model) {

		ContactPersonDto dto = new ContactPersonDto();
		dto.setAnsp_id(model.getAnsp_id());
		dto.setZusammenfassung(model.getAnrede() + " " + model.getVorname() + " " + model.getNachname());

		return dto;
	}

}
