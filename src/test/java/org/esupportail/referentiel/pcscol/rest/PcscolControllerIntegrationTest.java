package org.esupportail.referentiel.pcscol.rest;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;
import java.util.Map;

import org.esupportail.referentiel.beans.ApprenantDto;
import org.esupportail.referentiel.beans.EtapeInscription;
import org.esupportail.referentiel.beans.EtudiantRef;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.boot.test.web.server.LocalServerPort;
import org.springframework.test.context.ActiveProfiles;
import org.springframework.test.web.reactive.server.EntityExchangeResult;
import org.springframework.test.web.reactive.server.WebTestClient;
import org.springframework.web.util.UriComponentsBuilder;

@SpringBootTest(webEnvironment = SpringBootTest.WebEnvironment.DEFINED_PORT, properties = { "app.mode_pegase=true",
		"app.mode_apogee=false" })
@ActiveProfiles("test")
class PcscolControllerIntegrationTest {

	@LocalServerPort
	private int port = 9090;

	@Value("${credential.userscredential.root.username}")
	private String username;

	@Value("${credential.userscredential.root.password}")
	private String password;

	private WebTestClient webTestClient;

	@BeforeEach
	void setUp() {
		webTestClient = WebTestClient.bindToServer().baseUrl("http://localhost:" + port).build();
	}

	@Test
	void testGetEtapesRef() {
		String url = "/pcscol/etapesReference";
		EntityExchangeResult<Map> response = webTestClient.get().uri(url)
				.headers(h -> h.setBasicAuth(username, password)).exchange().expectStatus().is2xxSuccessful()
				.expectBody(Map.class).returnResult();
		assertNotNull(response.getResponseBody());
	}

	@Test
	void testGetDiplomesRef() {
		String url = "/pcscol/diplomesReference";
		EntityExchangeResult<Object[]> response = webTestClient.get().uri(url)
				.headers(h -> h.setBasicAuth(username, password)).exchange().expectStatus().is2xxSuccessful()
				.expectBody(Object[].class).returnResult();
		assertNotNull(response.getResponseBody());
		System.out.println("Reponse : " + response.getResponseBody().length + " diplomes trouves.");
	}

	@Test
	void testRecupererListeEtuParEtpEtDiplome() {

		String codeComposante = "ETAB00";
		String annee = "2021";
		String codeEtape = "MST-CIEA-A1";
		String versionEtape = "ETAB00";
		String codeDiplome = "MST-CIEA";
		String versionDiplome = "ETAB00";

		String baseUrl = "/pcscol/listEtuParEtapeEtDiplome";
		String url = UriComponentsBuilder.fromUriString(baseUrl).queryParam("codeComposante", codeComposante)
				.queryParam("annee", annee).queryParam("codeEtape", codeEtape).queryParam("versionEtape", versionEtape)
				.queryParam("codeDiplome", codeDiplome).queryParam("versionDiplome", versionDiplome).toUriString();

		EntityExchangeResult<ApprenantDto[]> response = webTestClient.get().uri(url)
				.headers(h -> h.setBasicAuth(username, password)).exchange().expectStatus().is2xxSuccessful()
				.expectBody(ApprenantDto[].class).returnResult();
		assertNotNull(response.getResponseBody());
		System.out.println("Reponse : " + response.getResponseBody().length + " apprenants trouves.");
	}

	@Test
	void testStudentListeEtapesInscription() {
		String codEtud = "000000001";
		String annee = "2021";

		String url = "/pcscol/studentListeEtapeInscription?codEtud=" + codEtud + "&annee=" + annee;
		System.out.println("URL : " + url);
		EntityExchangeResult<EtapeInscription[]> response = webTestClient.get().uri(url)
				.headers(h -> h.setBasicAuth(username, password)).exchange().expectStatus().is2xxSuccessful()
				.expectBody(EtapeInscription[].class).returnResult();

		assertNotNull(response.getResponseBody());
		System.out.println("Reponse : " + response.getResponseBody().length + " etapes d'inscription trouvees.");
	}

	@Test
	void testRecupererAnneesIa() {
		String codEtud = "000000001";
		String url = "/pcscol/anneesIa?codEtud=" + codEtud;
		System.out.println("URL : " + url);
		EntityExchangeResult<List> response = webTestClient.get().uri(url)
				.headers(h -> h.setBasicAuth(username, password)).exchange().expectStatus().is2xxSuccessful()
				.expectBody(List.class).returnResult();

		assertNotNull(response.getResponseBody());
		assertTrue(response.getResponseBody().size() > 0, "La liste des annees d'inscription ne doit pas etre vide.");
		assertEquals(2, response.getResponseBody().size(),
				"La liste des annees d'inscription doit contenir 2 elements.");
		System.out.println("Reponse : " + response.getResponseBody() + " annees d'inscription trouvees.");
	}

	@Test
	void testGetEtudiantRef() {

		String codeApprenant = "000000001";
		String annee = "2021";
		String url = "/pcscol/etudiantRef?codEtud=" + codeApprenant + "&annee=" + annee;
		System.out.println("URL : " + url);

		EntityExchangeResult<EtudiantRef> response = webTestClient.get().uri(url)
				.headers(h -> h.setBasicAuth(username, password)).exchange().expectStatus().is2xxSuccessful()
				.expectBody(EtudiantRef.class).returnResult();

		EtudiantRef etudiant = response.getResponseBody();
		assertNotNull(etudiant, "Le corps de la reponse ne doit pas etre null");
		assertEquals(codeApprenant, etudiant.getCod_ind(), "Le code etudiant doit correspondre a celui demande");
	}

}