package rest.helper;

import java.util.List;

import javax.ws.rs.core.Response;
import ch.ivyteam.ivy.bpm.error.BpmError;
import ch.ivyteam.util.IvyRuntimeException;



public class KpbResource {
	
		
	public static Response buildResponseFromBpmError(IvyRuntimeException e) {
		
		Throwable error = e.getCause();
		BpmError bpmError = (BpmError)error;
		
		 Throwable cause = bpmError.getTechnicalCause();
		    String detailsFromTC ="";
		    int maxDepth = 100;
		    int counter = 0;

		    while (cause != null && counter < maxDepth) {
		    	detailsFromTC += " --- " + cause.getMessage();
		        cause = cause.getCause();
		        counter++;
		    }
		
		
		String errorId = (bpmError.getId() != null ) ? (bpmError.getId()) : "";
		String errorCode = (bpmError.getErrorCode() != null ) ? (bpmError.getErrorCode()) : "";
		String message = (bpmError.getErrorMessage() != null ) ? (bpmError.getErrorMessage()) : "";
		String errorTimestamp = (bpmError.getCreatedAt() != null ) ? (bpmError.getCreatedAt().toString()) : "";
		String summary = (bpmError.getAttribute("summary") != null ) ? (bpmError.getAttribute("summary").toString()) : "";
		String details = (bpmError.getAttribute("details") != null ) ? (bpmError.getAttribute("details").toString()) : "";
		int statusCode = (bpmError.getAttribute("httpCode") != null ) ? ((int)bpmError.getAttribute("httpCode")) : 400;
		
		String ResultMsg = "{"
				+ "\"errorId\": \""+errorId+"\","
				+ "\"errorCode\": \""+errorCode+"\","
				+ "\"message\": \""+message+"\","
				+ "\"errorTimestamp\": \""+errorTimestamp+"\","
				+ "\"errorSummary\": \""+summary+"\","
				+ "\"errorDetails\": \""+detailsFromTC+"\","
				+ "\"statusCode\": \""+statusCode+"\""
				+ "}";
	
		
		return Response.status(statusCode).entity(ResultMsg).build();
	}
	
public static Response buildResponseFromBpmErrorList(List<IvyRuntimeException> eList) {
		String EndMsg = "";
	for(IvyRuntimeException e:eList) {
		Throwable error = e.getCause();
		BpmError bpmError = (BpmError)error;
		
		 Throwable cause = bpmError.getTechnicalCause();
		    String detailsFromTC ="";
		    int maxDepth = 100;
		    int counter = 0;

		    while (cause != null && counter < maxDepth) {
		    	detailsFromTC += " --- " + cause.getMessage();
		        cause = cause.getCause();
		        counter++;
		    }
		
		
		String errorId = (bpmError.getId() != null ) ? (bpmError.getId()) : "";
		String errorCode = (bpmError.getErrorCode() != null ) ? (bpmError.getErrorCode()) : "";
		String message = (bpmError.getErrorMessage() != null ) ? (bpmError.getErrorMessage()) : "";
		String errorTimestamp = (bpmError.getCreatedAt() != null ) ? (bpmError.getCreatedAt().toString()) : "";
		String summary = (bpmError.getAttribute("summary") != null ) ? (bpmError.getAttribute("summary").toString()) : "";
		String details = (bpmError.getAttribute("details") != null ) ? (bpmError.getAttribute("details").toString()) : "";
		int statusCode = (bpmError.getAttribute("httpCode") != null ) ? ((int)bpmError.getAttribute("httpCode")) : 400;
	
	
		String ResultMsg = "{"
				+ "\"errorId\": \""+errorId+"\","
				+ "\"errorCode\": \""+errorCode+"\","
				+ "\"message\": \""+message+"\","
				+ "\"errorTimestamp\": \""+errorTimestamp+"\","
				+ "\"errorSummary\": \""+summary+"\","
				+ "\"errorDetails\": \""+detailsFromTC+"\","
				+ "\"statusCode\": \""+statusCode+"\""
				+ "}";
		EndMsg += ResultMsg + "# ";	
	}
		int statusCode = 400;
	
		
		return Response.status(statusCode).entity(EndMsg).build();
	}
	
	public static Response buildResponseForSuccessWithMessage(String msg) {
	
		String ResultMsg = "{"
				+ "\"successMessage\": \""+msg+"\",\r\n"
				+ "  \"statusCode\": 200\r\n"
				+ "}";
		
		return Response.ok(ResultMsg).build();  
		
	}
			

}
