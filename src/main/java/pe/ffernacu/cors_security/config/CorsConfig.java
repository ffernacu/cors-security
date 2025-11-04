package pe.ffernacu.cors_security.config;

import org.springframework.context.annotation.Configuration;
import org.springframework.web.servlet.config.annotation.CorsRegistry;
import org.springframework.web.servlet.config.annotation.WebMvcConfigurer;

@Configuration
public class CorsConfig implements WebMvcConfigurer {

    /**
     * @param registry usado para aplicaciones sin autentication
     */
    @Override
    public void addCorsMappings(CorsRegistry registry) {
        registry.addMapping("/api/**")
                .allowedOrigins("https://www.google.com")
                .allowedMethods("GET", "OPTIONS")
                .allowCredentials(true).maxAge(3600);
    }

}
