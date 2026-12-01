package inditex.com.prueba.application.service;

import inditex.com.prueba.application.port.in.PrecioUseCase;
import inditex.com.prueba.application.port.out.PrecioRepositoryPort;
import inditex.com.prueba.domain.model.Precio;

import java.time.OffsetDateTime;
import java.util.Optional;

public class PrecioService implements PrecioUseCase {

    private final PrecioRepositoryPort precioRepositoryPort;

    public PrecioService(PrecioRepositoryPort precioRepositoryPort){
        this.precioRepositoryPort = precioRepositoryPort;
    }

    @Override
    public Optional<Precio> getPrecioAplicable(OffsetDateTime fechaAplicacion, Long cadenaId, Long productoId) {
        return precioRepositoryPort.getPrecioAplicable(fechaAplicacion, cadenaId, productoId);
    }
}
