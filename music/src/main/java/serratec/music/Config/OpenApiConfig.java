package serratec.music.Config;

import java.util.List;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

import io.swagger.v3.oas.models.OpenAPI;
import io.swagger.v3.oas.models.info.Contact;
import io.swagger.v3.oas.models.info.Info;
import io.swagger.v3.oas.models.info.License;
import io.swagger.v3.oas.models.servers.Server;

@Configuration
public class OpenApiConfig {

	@Bean
	public OpenAPI myOpenAPI() {
		Server devServer = new Server();
		devServer.setUrl("http://localhost:8080");
		devServer.setDescription("Servidor Local");

		Contact contato = new Contact();
		contato.setEmail("amandafereira68@gmail.com");
		contato.setName("Amanda Francisco Ferreira");
		contato.setUrl("https://x.com/togejjk");

		License apacheLicense = new License().name("Apache License Version 2.0")
				.url("https://www.apache.org/licenses/LICENSE-2.0");

		Info info = new Info().title("API - Serratec Music").version("1.0").contact(contato)
				.description("API de musica.")
				.termsOfService("https://www.serratec.org.br/").license(apacheLicense);

		return new OpenAPI().info(info).servers(List.of(devServer));
	}

}