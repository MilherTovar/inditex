package inditex.com.prueba.adapter.out.persistence;

import inditex.com.prueba.adapter.out.persistence.mapper.PrecioPersistenceMapper;
import inditex.com.prueba.adapter.out.persistence.springdata.PrecioJpaRepository;
import inditex.com.prueba.application.port.out.PrecioRepositoryPort;
import inditex.com.prueba.domain.model.Precio;
import lombok.RequiredArgsConstructor;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Component;

import java.time.LocalDateTime;
import java.time.OffsetDateTime;
import java.time.ZoneOffset;
import java.util.Optional;

@Component
@RequiredArgsConstructor
public class JpaPrecioRepositoryAdapter implements PrecioRepositoryPort {

    private static final Logger logger = LoggerFactory.getLogger(JpaPrecioRepositoryAdapter.class);

    private final PrecioJpaRepository precioJpaRepository;

    private final PrecioPersistenceMapper precioPersistenceMapper;

    @Override
    public Optional<Precio> getPrecioAplicable(OffsetDateTime fechaAplicacion, Long cadenaId, Long productoId) {
        logger.info("Get Precio aplicable, FechaAplicacion: {}, Cadena: {}, Producto {} - Repository",
                fechaAplicacion, cadenaId, productoId);
        LocalDateTime fecha = fechaAplicacion
                .withOffsetSameInstant(ZoneOffset.UTC)
                .toLocalDateTime();
        return precioJpaRepository
                .findFirstByBrandIdAndProductIdAndFechaInicialLessThanEqualAndFechaFinalGreaterThanEqualOrderByPrioridadDescFechaInicialDesc(
                        cadenaId, productoId, fecha, fecha)
                .map(precioPersistenceMapper::map);
    }
}
