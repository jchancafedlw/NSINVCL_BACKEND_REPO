package gob.osinergmin.scop3.inventarios;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.boot.builder.SpringApplicationBuilder;
import org.springframework.boot.web.servlet.support.SpringBootServletInitializer;
import org.springframework.scheduling.annotation.EnableScheduling;

@SpringBootApplication(scanBasePackages = {"gob.osinergmin.scop3.inventarios"})
@EnableScheduling
public class Nscop3Application extends SpringBootServletInitializer {


	@Override
	protected SpringApplicationBuilder configure(SpringApplicationBuilder application) {
		return application.sources(Nscop3Application.class);
	}
	
	public static void main(String[] args) {
		SpringApplication.run(Nscop3Application.class, args);
	}

}
