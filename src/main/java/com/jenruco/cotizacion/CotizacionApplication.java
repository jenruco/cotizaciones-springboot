package com.jenruco.cotizacion;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

import io.swagger.v3.oas.annotations.OpenAPIDefinition;
import io.swagger.v3.oas.annotations.info.Info;

@OpenAPIDefinition(
	info = @Info(
		title = "APIs para gestión de cotizaciones",
		version = "1.0",
		description = "Se exponen las APIs para crear y gestionar productos, clientes y cotizaciones"
	)
)
@SpringBootApplication
public class CotizacionApplication {

	public static void main(String[] args) {
		SpringApplication.run(CotizacionApplication.class, args);
	}

}
