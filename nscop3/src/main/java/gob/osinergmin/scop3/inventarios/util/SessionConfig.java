package gob.osinergmin.scop3.inventarios.util;

import jakarta.servlet.SessionCookieConfig;

import org.apache.tomcat.util.http.Rfc6265CookieProcessor;
import org.apache.tomcat.util.http.SameSiteCookies;
import org.springframework.boot.web.embedded.tomcat.TomcatContextCustomizer;
import org.springframework.boot.web.servlet.ServletContextInitializer;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class SessionConfig {

    @Bean
    public TomcatContextCustomizer sameSiteCookiesConfig() {
        return context -> {
            // Forzar SameSite=None
            Rfc6265CookieProcessor cookieProcessor = new Rfc6265CookieProcessor();
            cookieProcessor.setSameSiteCookies(SameSiteCookies.NONE.getValue());
            context.setCookieProcessor(cookieProcessor);

            // Configuracion del JSESSIONID
            SessionCookieConfig sessionCookieConfig = context.getServletContext().getSessionCookieConfig();
            sessionCookieConfig.setHttpOnly(true);
            sessionCookieConfig.setSecure(true);
            sessionCookieConfig.setPath("/");
            cookieProcessor.setSameSiteCookies("None");
             sessionCookieConfig.setDomain("srvdesasgd.osinergmin.gob.pe");
        };
    }
}