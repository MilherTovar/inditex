package inditex.com.prueba.application.port.out;

import inditex.com.prueba.domain.model.Precio;

import java.time.OffsetDateTime;
import java.util.Optional;

public interface PrecioRepositoryPort {
    Optional<Precio> getPrecioAplicable(OffsetDateTime fechaAplicacion, Long cadenaId, Long productoId);
}
