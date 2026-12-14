package apogee.test.etudiant;

import org.springframework.http.HttpHeaders;
import org.springframework.http.ResponseEntity;
import org.springframework.web.client.RestClient;

public class ExternalApiService {

	private final RestClient restClient;

	public ExternalApiService(RestClient.Builder restClientBuilder) {
		this.restClient = restClientBuilder.build();
	}

	public ResponseEntity<String> callExternalApiWithBasicAuth(String url, String username, String password) {
		return restClient.get()
				.uri(url)
				.header(HttpHeaders.AUTHORIZATION, buildBasicAuthHeader(username, password))
				.retrieve()
				.toEntity(String.class);
	}

	private String buildBasicAuthHeader(String username, String password) {
		return "Basic " + HttpHeaders.encodeBasicAuth(username, password, null);
	}

}