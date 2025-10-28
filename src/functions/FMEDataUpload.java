package functions;

import java.io.IOException;
import java.io.UnsupportedEncodingException;
import java.net.URLEncoder;
import java.net.URI;
import java.net.http.HttpClient;
import java.net.http.HttpRequest;
import java.net.http.HttpResponse;
import com.fasterxml.jackson.core.JsonProcessingException;
import com.fasterxml.jackson.databind.ObjectMapper;

import ch.ivyteam.ivy.environment.Ivy;

public class FMEDataUpload {		
	public static void uploadSchoolData(Object data, String dataclass, String schoolLocation) {
		
		//String json = lst.toString(); // Liste in JSON umwandeln
		ObjectMapper mapper = new ObjectMapper();
		String json = "";
		String encodedJson = "";
		try {
			json = mapper.writeValueAsString(data);
			encodedJson = URLEncoder.encode(json, "UTF-8");
		} catch (UnsupportedEncodingException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		} catch (JsonProcessingException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
					
		
        String body = "param_dev_test_prod=DEV" +
                "&param_json_text=" + encodedJson +
                "&tm_tag=Tagsueber_Kurze_Jobs" +
                "&opt_showresult=false" +
                "&param_adress_id=" + schoolLocation +
                "&param_dc="+ dataclass +
                "&opt_servicemode=sync" +
                "&token=a0b5c443178df3cd915ccd0132fed2c33af362c0";

      HttpRequest request = HttpRequest.newBuilder()
              .uri(URI.create("https://fmeprod.gkdpb.de/fmejobsubmitter/Kreis%20PB%20-%20Schuldaten%20-%20Intern/0205%20Schuldaten%20in%20SDE%20schreiben%20%5BDEV%5D.fmw"))
              .header("Content-Type", "application/x-www-form-urlencoded")
              .POST(HttpRequest.BodyPublishers.ofString(body))
              .build();
			
      HttpClient client = HttpClient.newHttpClient();
      
		try {
			HttpResponse<String> response = client.send(request, HttpResponse.BodyHandlers.ofString());
			//HttpResponse<String> response = client.send(request, BodyHandlers.ofString());
		} catch (IOException e) {
			// TODO Auto-generated catch block
			Ivy.log().info(e);
		} catch (InterruptedException e) {
			// TODO Auto-generated catch block
			Ivy.log().info(e);
		}
	}
	
public static HttpResponse<String> triggerFME(String triggerError) {
		
		//String json = lst.toString(); // Liste in JSON umwandeln
							
		
        String body = "param_dev_test_prod=DEV" +
                "&opt_showresult=false" +
                "&opt_servicemode=sync" +
                "&param_trigger_error=" + triggerError +
                "&token=a0b5c443178df3cd915ccd0132fed2c33af362c0";

      HttpRequest request = HttpRequest.newBuilder()
              .uri(URI.create("https://fmetest.gkdpb.de/fmejobsubmitter/Kreis%20PB%20-%20Schuldaten%20-%20Intern/0205%20Schuldaten%20in%20SDE%20schreiben_API%20%5BDEV%5D.fmw"))
              .header("Content-Type", "application/x-www-form-urlencoded")
              .POST(HttpRequest.BodyPublishers.ofString(body))
              .build();
			
      HttpClient client = HttpClient.newHttpClient();
      
		try {
			HttpResponse<String> response = client.send(request, HttpResponse.BodyHandlers.ofString());
			//HttpResponse<String> response = client.send(request, BodyHandlers.ofString());
			return response;
		} catch (IOException e) {
			// TODO Auto-generated catch block
			Ivy.log().info(e);
		} catch (InterruptedException e) {
			// TODO Auto-generated catch block
			Ivy.log().info(e);
		}
		return null;
	}
}