package apogee.test.etudiant;

import org.esupportail.referentiel.beans.ApogeeMap;
import org.junit.jupiter.api.Test;
import org.springframework.http.HttpHeaders;
import org.springframework.http.MediaType;
import org.springframework.web.reactive.function.client.WebClient;

import reactor.core.publisher.Mono;

public class ApogeeTestRest {

	String baseUrl = "http://cri146.admc.parisnanterre.fr:8080";
	String login = "root";
	String password = "root";

	private final WebClient webClient = WebClient.builder()
			.baseUrl(baseUrl)
			.defaultHeaders(header -> {
				header.set(HttpHeaders.ACCEPT, MediaType.APPLICATION_JSON_VALUE);
				header.setBasicAuth(login, password);
			})
			.build();

	@Test
	public void test1() {
		ApogeeMap apogeeMap = webClient.get()
				.uri(uriBuilder -> uriBuilder.path("/apogee/etapesByEtudiantAndAnnee")
						.queryParam("codEtud", "35006817")
						.queryParam("annee", "2020")
						.build())
				.retrieve()
				.bodyToMono(ApogeeMap.class)
				.block();

		System.out.println(apogeeMap.getListeEtapeInscriptions());
		// etapesByEtudiantAndAnnee?codeEtud=38004031&annee=2020
	}

	@Test
	public void etapesByEtudiantAndAnnee() {
		Mono<ApogeeMap> mono = webClient.get()
				.uri(uriBuilder -> uriBuilder.path("/apogee/etapesByEtudiantAndAnnee")
						.queryParam("codEtud", "35006817")
						.queryParam("annee", "2020")
						.build())
				.retrieve()
				.bodyToMono(ApogeeMap.class);
		ApogeeMap apogeeMap = mono.block();

		System.out.println(apogeeMap);
	}

}