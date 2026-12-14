package apogee.test.etudiant;

import org.esupportail.referentiel.ldap.entities.Person;
import org.junit.jupiter.api.Test;
import org.springframework.http.MediaType;
import org.springframework.web.client.RestClient;
import org.springframework.web.reactive.function.client.WebClient;

import reactor.core.publisher.Mono;

public class TestLdap {

	String baseUrl = "http://localhost:8080";
	String login = "root";
	String password = "root";

	@Test
	public void testLdapWebCLient() {
		FormSearchTest person = new FormSearchTest("boop", "");
		Mono<FormSearchTest> m = Mono.just(person);
		Mono<Person[]> result = ldapSearchByForm(m);
		Person[] list = result.block();
		if (list == null) {
			return;
		}
		for (Person p : list) {
			System.out.println(p.getCn() + ": " + p.getMail());
			System.out.println(p);
		}
	}

	@Test
	public void returnDefaultMessage() throws Exception {
		FormSearchTest person = new FormSearchTest("boop", "");

		Person[] result = WebClient.builder()
				.baseUrl(baseUrl)
				.defaultHeaders(header -> header.setBasicAuth(login, password))
				.build()
				.post()
				.uri("/ldap/etudiant")
				.header("X-COM-PERSIST", "true")
				.accept(MediaType.APPLICATION_JSON)
				.bodyValue(person)
				.retrieve()
				.bodyToMono(Person[].class)
				.block();

		if (result != null && result.length > 0) {
			System.out.println(result[0]);
		}

	}

	public Mono<Person[]> ldapSearchByForm(Mono<FormSearchTest> form) {
		WebClient webClient = WebClient.builder().baseUrl(baseUrl)
				.defaultHeaders(header -> header.setBasicAuth(login, password)).build();
		return webClient.post().uri("/ldap/etudiant").accept(MediaType.APPLICATION_JSON)
				.body(form, FormSearchTest.class).retrieve().bodyToMono(Person[].class);
	}

	@Test
	public void testLdapWebCLient2() {
		WebClient webClient = WebClient.builder().baseUrl(baseUrl)
				.defaultHeaders(header -> header.setBasicAuth(login, password)).build();
		Mono<Person[]> test = webClient.get().uri("/ldap/bySupannAliasLogin?login=acheraga&base=default")
				.accept(MediaType.APPLICATION_JSON).retrieve().bodyToMono(Person[].class);
		Person[] list = test.block();
		if (list == null) {
			return;
		}
		for (Person p : list) {
			System.out.println(p.getCn() + ": " + p.getMail());
			System.out.println(p);
		}
	}

	@Test
	public void testLdapWebCLient3() {
		ExternalApiService externalApiService = new ExternalApiService(RestClient.builder());
		externalApiService.callExternalApiWithBasicAuth(
				"http://localhost:8080/ldap/bySupannAliasLogin?login=acheraga&base=default",
				login,
				password);
	}
}