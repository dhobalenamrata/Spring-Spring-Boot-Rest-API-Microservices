package com.nit;

import java.util.Locale;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.Bean;
import org.springframework.web.servlet.i18n.LocaleChangeInterceptor;
import org.springframework.web.servlet.i18n.SessionLocaleResolver;

@SuppressWarnings("deprecation")
@SpringBootApplication
public class MvcProj12I18nApplication {
	
	@Bean(name="localeResolver") // fixed bean id
	public SessionLocaleResolver createResolver() {		
		SessionLocaleResolver resolver = new SessionLocaleResolver();
		resolver.setDefaultLocale(new Locale("en", "US"));
		return resolver;
	}
	
	@Bean(name="lci")
	public LocaleChangeInterceptor createInterceptor() {
		LocaleChangeInterceptor lci = new LocaleChangeInterceptor();
		lci.setParamName("lang");
		return lci;
	}
	
	public static void main(String[] args) {
		SpringApplication.run(MvcProj12I18nApplication.class, args);
	}

}
