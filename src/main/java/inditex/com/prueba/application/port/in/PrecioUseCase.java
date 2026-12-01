package inditex.com.prueba.application.port.in;

import inditex.com.prueba.domain.model.Precio;

import java.time.OffsetDateTime;
import java.util.Optional;

public interface PrecioUseCase {
    Optional<Precio> getPrecioAplicable(OffsetDateTime fechaAplicacion, Long cadenaId, Long productoId);
}
