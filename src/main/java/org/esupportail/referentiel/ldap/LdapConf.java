package org.esupportail.referentiel.ldap;

import java.util.ArrayList;
import java.util.List;

import org.esupportail.referentiel.ldap.repositories.PersonRepository;
import org.springframework.boot.context.properties.ConfigurationProperties;
import org.springframework.boot.context.properties.EnableConfigurationProperties;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.data.ldap.repository.config.EnableLdapRepositories;
import org.springframework.ldap.core.LdapTemplate;
import org.springframework.ldap.core.support.BaseLdapPathContextSource;
import org.springframework.ldap.core.support.LdapContextSource;
import org.springframework.util.Assert;

@Configuration
@EnableConfigurationProperties(LdapConf.LdapConnectionProperties.class)
@EnableLdapRepositories(basePackageClasses = PersonRepository.class)
public class LdapConf {

	@Bean
	BaseLdapPathContextSource ldapContextSource(LdapConnectionProperties properties) {
		Assert.notEmpty(properties.getUrls(), "spring.ldap.urls must contain at least one LDAP URL");

		LdapContextSource contextSource = new LdapContextSource();
		contextSource.setUrls(properties.getUrls().toArray(String[]::new));
		contextSource.setBase(properties.getBase());
		contextSource.setUserDn(properties.getUsername());
		contextSource.setPassword(properties.getPassword());
		contextSource.afterPropertiesSet();
		return contextSource;
	}

	@Bean
	LdapTemplate ldapTemplate(BaseLdapPathContextSource contextSource) {
		return new LdapTemplate(contextSource);
	}

	@ConfigurationProperties(prefix = "spring.ldap")
	public static class LdapConnectionProperties {
		private List<String> urls = new ArrayList<>();
		private String username;
		private String password;
		private String base;

		public List<String> getUrls() {
			return urls;
		}

		public void setUrls(List<String> urls) {
			this.urls = urls;
		}

		public String getUsername() {
			return username;
		}

		public void setUsername(String username) {
			this.username = username;
		}

		public String getPassword() {
			return password;
		}

		public void setPassword(String password) {
			this.password = password;
		}

		public String getBase() {
			return base;
		}

		public void setBase(String base) {
			this.base = base;
		}
	}
}