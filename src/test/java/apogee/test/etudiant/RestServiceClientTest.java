package apogee.test.etudiant;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.client.RestClient;

class RestServiceClientTest {

	@Test
	void testCallExternalApiWithBasicAuth() {
		ResponseEntity<String> response = new ExternalApiService(RestClient.builder())
				.callExternalApiWithBasicAuth(
						"http://localhost:8080/ldap/bySupannAliasLogin?login=acheraga&base=default",
						"root",
						"root");
		assertEquals(HttpStatus.OK, response.getStatusCode());
		printResponse(response);
	}

	private void printResponse(ResponseEntity<String> response) {
		System.out.println("++++++++++++++++" + response.getBody());
	}

}