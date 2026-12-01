package inditex.com.prueba.domain.model;

import lombok.Builder;
import lombok.Data;
import lombok.Getter;
import lombok.Setter;

import java.math.BigDecimal;
import java.time.LocalDateTime;

@Data
@Builder
@Getter
@Setter
public class Precio {
    Long brandId;
    Long productoId;
    Integer priceList;
    LocalDateTime fechaInicial;
    LocalDateTime fechaFinal;
    Integer prioridad;
    BigDecimal precio;
    String currency;
}
