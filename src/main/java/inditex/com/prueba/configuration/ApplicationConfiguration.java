package inditex.com.prueba.configuration;

import inditex.com.prueba.application.port.in.PrecioUseCase;
import inditex.com.prueba.application.port.out.PrecioRepositoryPort;
import inditex.com.prueba.application.service.PrecioService;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class ApplicationConfiguration {

    @Bean
    public PrecioUseCase precioUseCase(PrecioRepositoryPort precioRepositoryPort){
        return new PrecioService(precioRepositoryPort);
    }

}
