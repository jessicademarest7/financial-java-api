package io.github.mariazevedo88.financialjavaapi.util.config;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.context.annotation.Profile;

import io.swagger.v3.oas.models.OpenAPI;
import io.swagger.v3.oas.models.info.Info;

/**
 * Class that implements the necessary settings for using OpenAPI/Swagger as an API documentation tool.
 *  
 * @author Mariana Azevedo
 * @since 04/04/2020
 */
@Configuration
@Profile({"dev"})
public class SwaggerConfiguration {
	
	@Value("${release.version}")
	private String releaseVersion;
	
	@Value("${api.version}")
	private String apiVersion;
	
	/**
	 * Method that configures the information about the API.
	 * 
	 * @author Mariana Azevedo
	 * @since 24/03/2020
	 *  
	 * @return <code>OpenAPI</code> object
	 */
	@Bean
	public OpenAPI api() {
		return new OpenAPI().info(new Info().title("Financial Java API")
				.description("Financial Java API - Endpoint's documentation")
				.version(releaseVersion.concat("_").concat(apiVersion)));
	}

}
