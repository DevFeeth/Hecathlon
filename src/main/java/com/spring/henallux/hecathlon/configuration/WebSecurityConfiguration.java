package com.spring.henallux.hecathlon.configuration;

import com.spring.henallux.hecathlon.constants.Constants;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.config.Customizer;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.config.annotation.web.configuration.EnableWebSecurity;
import org.springframework.security.config.annotation.web.configurers.HeadersConfigurer;
import org.springframework.security.crypto.argon2.Argon2PasswordEncoder;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.security.web.SecurityFilterChain;

@Configuration
@EnableWebSecurity
public class WebSecurityConfiguration {
	public static final String LOGIN_PAGE_URL = "/login";
	private static final String CONTENT_SECURITY_POLICY =
			"default-src 'self'; script-src 'self'; style-src 'self'; img-src 'self' data:; object-src 'none'; base-uri 'self'; frame-ancestors 'self'";

	@Bean
	public SecurityFilterChain securityFilterChain(HttpSecurity http,
												   @Value("${hecathlon.remember-me-key}") String rememberMeKey) throws Exception {
		http
				.authorizeHttpRequests(requests -> requests
						.requestMatchers("/", "/css/**", "/images/**", "/js/**", "/a-propos", "/confidentialite", "/cookies", "/conditions-generales", "/mentions-legales", "/sports", "/sports/**", "/produits/**", "/panier", "/panier/**", "/inscription", "/error", LOGIN_PAGE_URL).permitAll()
						.anyRequest().authenticated()
				)
				.formLogin(form -> form
						.loginPage(LOGIN_PAGE_URL)
						.usernameParameter("email")
						.defaultSuccessUrl("/")
						.permitAll()
				)
				.rememberMe(remember -> remember
						.key(rememberMeKey)
						.tokenValiditySeconds(14 * 24 * 3600)
				)
				.headers(headers -> headers
						.contentSecurityPolicy(csp -> csp.policyDirectives(CONTENT_SECURITY_POLICY))
						.frameOptions(HeadersConfigurer.FrameOptionsConfig::sameOrigin)
				)
				.logout(logout -> logout
						.logoutUrl("/logout")
						.logoutSuccessUrl("/")
						.deleteCookies(Constants.CART_COOKIE)
						.permitAll()
				);

		return http.build();
	}

	@Bean
	public PasswordEncoder passwordEncoder() {
		return Argon2PasswordEncoder.defaultsForSpringSecurity_v5_8();
	}

}
