package br.com.etecfer.enciclopediacopa.config;

import java.nio.file.Paths;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.context.annotation.Configuration;
import org.springframework.web.servlet.config.annotation.ResourceHandlerRegistry;
import org.springframework.web.servlet.config.annotation.WebMvcConfigurer;

// Mantém acessíveis as fotos locais salvas pelas versões anteriores.
@Configuration
public class UploadWebConfig implements WebMvcConfigurer {

    @Value("${app.upload.dir:uploads}")
    private String diretorio;

    @Override
    public void addResourceHandlers(ResourceHandlerRegistry registry) {
        String pasta = Paths.get(diretorio).toAbsolutePath().toUri().toString();
        if (!pasta.endsWith("/")) {
            pasta += "/";
        }
        registry.addResourceHandler("/uploads/**").addResourceLocations(pasta);
    }
}
