package inditex.com.prueba.adapter.in.web;

import inditex.com.prueba.adapter.in.web.dto.PreciosDTO;
import inditex.com.prueba.api.PreciosApi;
import inditex.com.prueba.application.port.in.PrecioUseCase;
import io.swagger.v3.oas.annotations.tags.Tag;
import lombok.RequiredArgsConstructor;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.time.OffsetDateTime;

@RestController
@RequestMapping("/api/precio")
@RequiredArgsConstructor
@Tag(name = "Recursos de Precios")
public class PreciosController implements PreciosApi {

    private static final Logger logger = LoggerFactory.getLogger(PreciosController.class);

    private final PrecioUseCase precioUseCase;
    private final PreciosWebMapper preciosWebMapper;

    @GetMapping(value = "/busquedaPrecios", produces = "application/json")
    public ResponseEntity<PreciosDTO> getPrecios(OffsetDateTime fechaAplicacion, Long cadenaId, Long productoId) {
        logger.info("Get Precios, FechaAplicacion: {}, Cadena: {}, Producto {} - Controller",
                fechaAplicacion, cadenaId, productoId);
        return precioUseCase.getPrecioAplicable(fechaAplicacion, cadenaId, productoId)
                .map(preciosWebMapper::map)
                .map(ResponseEntity::ok)
                .orElseGet(() -> ResponseEntity.notFound().build());
    }
}