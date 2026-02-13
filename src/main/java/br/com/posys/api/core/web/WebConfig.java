package br.com.posys.api.core.web;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.context.annotation.Configuration;
import org.springframework.web.servlet.config.annotation.CorsRegistry;
import org.springframework.web.servlet.config.annotation.WebMvcConfigurer;

import java.util.List;

@Configuration
public class WebConfig implements WebMvcConfigurer {
    @Value("${posys.web-config.allowed-origin}")
    private List<String> allowedOrigin;

    @Override
    public void addCorsMappings(CorsRegistry registry) {
        registry
            .addMapping("/**")
            .allowedMethods("*")
            .allowedOrigins(getOrigin());
    }
    public String[] getOrigin() {
        var size = allowedOrigin.size();
        var originArray = new String[size];
        return allowedOrigin.toArray(originArray);
    }
}
