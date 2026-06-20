package com.example.mod1.CakeBaker;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.ApplicationContext;

@SpringBootApplication
public class CakeBakerApplication {

	public static void main(String[] args) {

		ApplicationContext context =
				SpringApplication.run(
						CakeBakerApplication.class,
						args
				);

		CakeBaker cakeBaker =
				context.getBean(CakeBaker.class);

		cakeBaker.bakeCake();
	}
}