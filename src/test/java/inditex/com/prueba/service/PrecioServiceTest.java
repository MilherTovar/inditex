package inditex.com.prueba.service;

import inditex.com.prueba.application.port.out.PrecioRepositoryPort;
import inditex.com.prueba.application.service.PrecioService;
import inditex.com.prueba.domain.model.Precio;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.math.BigDecimal;
import java.time.OffsetDateTime;
import java.util.Optional;

import static org.assertj.core.api.Assertions.assertThat;
import static org.mockito.Mockito.when;

@ExtendWith(MockitoExtension.class)
class PrecioServiceTest {

    private static final OffsetDateTime FECHA = OffsetDateTime.parse("2020-06-14T16:00:00Z");
    private static final Long CADENA = 1L;
    private static final Long PRODUCTO = 35455L;

    @Mock
    private PrecioRepositoryPort precioRepositoryPort;

    @InjectMocks
    private PrecioService precioService;

    @Test
    void delegaEnElPuertoYDevuelveElPrecio() {
        Precio precio = Precio.builder().priceList(2).precio(new BigDecimal("25.45")).build();
        when(precioRepositoryPort.getPrecioAplicable(FECHA, CADENA, PRODUCTO)).thenReturn(Optional.of(precio));

        assertThat(precioService.getPrecioAplicable(FECHA, CADENA, PRODUCTO)).contains(precio);
    }

    @Test
    void devuelveVacioSiNoHayTarifa() {
        when(precioRepositoryPort.getPrecioAplicable(FECHA, CADENA, 999L)).thenReturn(Optional.empty());

        assertThat(precioService.getPrecioAplicable(FECHA, CADENA, 999L)).isEmpty();
    }

}