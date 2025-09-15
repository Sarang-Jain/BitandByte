package com.bitnbyte.bitnbyte;

import io.swagger.v3.oas.annotations.ExternalDocumentation;
import io.swagger.v3.oas.annotations.OpenAPIDefinition;
import io.swagger.v3.oas.annotations.info.Contact;
import io.swagger.v3.oas.annotations.info.Info;
import jdk.jfr.Description;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.ApplicationContext;

//Swagger related//
@OpenAPIDefinition(
		info = @Info(
				title="API Implementations",
				description="Category and Product APIS",
				version="1,0",
				contact=@Contact(
						name="Sarang Jain",
						email="sarang@gmail.com"
				)
		),
		externalDocs = @ExternalDocumentation(
				description="Detailed Doc URL",
				url="google.com"
		)
)
@SpringBootApplication
public class BitnbyteApplication {

	private static final Logger log= LoggerFactory.getLogger(BitnbyteApplication.class);

	public static void main(String[] args) {
		SpringApplication.run(BitnbyteApplication.class, args);
		//ApplicationContext context =SpringApplication.run(BitnbyteApplication.class, args);

		//MySecondapp mysecondapp= context.getBean(MySecondapp.class);
		//mysecondapp.fetchmyappObject();

		//Logger related//

		String str= "test";
		log.info("This is just {} informations",str);
//		log.warn("This is just warning");
//		log.debug("This is debugging");
//		log.error("This is error message");
//		log.trace("This is lowest level of trace");
	}


}
