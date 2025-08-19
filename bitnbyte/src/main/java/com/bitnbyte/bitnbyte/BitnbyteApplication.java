package com.bitnbyte.bitnbyte;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.ApplicationContext;

@SpringBootApplication
public class BitnbyteApplication {

	public static void main(String[] args) {
		SpringApplication.run(BitnbyteApplication.class, args);
		//ApplicationContext context =SpringApplication.run(BitnbyteApplication.class, args);

		//MySecondapp mysecondapp= context.getBean(MySecondapp.class);
		//mysecondapp.fetchmyappObject();
	}


}
