
package rw.ac.auca.sole_link_shoe_marketplace;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.boot.tomcat.servlet.TomcatServletWebServerFactory;
import org.springframework.boot.web.server.WebServerFactoryCustomizer;
import org.springframework.context.annotation.Bean;

@SpringBootApplication
public class SoleLinkShoeMarketplaceApplication {

	public static void main(String[] args) {
		SpringApplication.run(SoleLinkShoeMarketplaceApplication.class, args);
	}

	@Bean
	public WebServerFactoryCustomizer<TomcatServletWebServerFactory> tomcatCustomizer() {
		return factory -> factory.addConnectorCustomizers(
				connector -> connector.setMaxLocaleCount(50));
	}
}
