package io.github.mariazevedo88.financialjavaapi.util.config;

import org.springframework.context.annotation.Configuration;

import com.zero_x_baadf00d.partialize.PartializeConverterManager;

import jakarta.annotation.PostConstruct;

import io.github.mariazevedo88.financialjavaapi.util.BigDecimalConverter;
import io.github.mariazevedo88.financialjavaapi.util.LocalDateTimeConverter;

/**
 * Class that implements the necessary settings for the API to works.
 *  
 * @author Mariana Azevedo
 * @since 02/04/2020
 */
@Configuration
public class FinancialApiConfiguration {
	
	/**
	 * Method that allow the initialization of Partialize converters.
	 * 
	 * @author Mariana Azevedo
	 * @since 17/09/2020
	 */
	@PostConstruct
	public void initPartialize(){
		PartializeConverterManager.getInstance().registerConverter(new LocalDateTimeConverter());
		PartializeConverterManager.getInstance().registerConverter(new BigDecimalConverter());
	}
}
