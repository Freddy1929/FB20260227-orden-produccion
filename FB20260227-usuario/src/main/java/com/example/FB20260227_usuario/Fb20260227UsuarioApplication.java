package com.example.FB20260227_usuario;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.boot.autoconfigure.jdbc.DataSourceAutoConfiguration; // <--- ESTA ES LA QUE FALTA

@SpringBootApplication(exclude = {DataSourceAutoConfiguration.class})
public class Fb20260227UsuarioApplication {
	public static void main(String[] args) {
		SpringApplication.run(Fb20260227UsuarioApplication.class, args);
	}
}
