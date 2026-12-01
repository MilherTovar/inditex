package inditex.com.prueba.adapter.out.persistence;

import inditex.com.prueba.PruebaApplication;

import inditex.com.prueba.adapter.out.persistence.mapper.PrecioPersistenceMapperImpl;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.CsvSource;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.orm.jpa.DataJpaTest;
import org.springframework.context.annotation.Import;
import org.springframework.test.context.ContextConfiguration;

import static org.assertj.core.api.Assertions.assertThat;

import java.time.OffsetDateTime;

@DataJpaTest
@ContextConfiguration(classes = PruebaApplication.class)
@Import({JpaPrecioRepositoryAdapter.class, PrecioPersistenceMapperImpl.class})
class JpaPrecioRepositoryAdapterTest {

    @Autowired
    private JpaPrecioRepositoryAdapter adapter;

    @ParameterizedTest
    @CsvSource({
            "2020-06-14T10:00:00Z, 1",
            "2020-06-14T16:00:00Z, 2",   // solapan 1 y 2 -> gana prioridad 1
            "2020-06-14T21:00:00Z, 1",
            "2020-06-15T10:00:00Z, 3",
            "2020-06-16T21:00:00Z, 4"
    })
    void devuelveLaTarifaDeMayorPrioridad(String fecha, int tarifaEsperada) {
        assertThat(adapter.getPrecioAplicable(OffsetDateTime.parse(fecha), 1L, 35455L))
                .hasValueSatisfying(p -> assertThat(p.getPriceList()).isEqualTo(tarifaEsperada));
    }

    @Test
    void losLimitesDelRangoSonInclusivos() {
        assertThat(adapter.getPrecioAplicable(OffsetDateTime.parse("2020-06-14T15:00:00Z"), 1L, 35455L))
                .hasValueSatisfying(p -> assertThat(p.getPriceList()).isEqualTo(2));
        assertThat(adapter.getPrecioAplicable(OffsetDateTime.parse("2020-06-14T18:30:00Z"), 1L, 35455L))
                .hasValueSatisfying(p -> assertThat(p.getPriceList()).isEqualTo(2));
    }

    @Test
    void devuelveVacioParaOtroProductoOCadenaOFechaSinTarifa() {
        assertThat(adapter.getPrecioAplicable(OffsetDateTime.parse("2020-06-14T16:00:00Z"), 1L, 99999L)).isEmpty();
        assertThat(adapter.getPrecioAplicable(OffsetDateTime.parse("2020-06-14T16:00:00Z"), 2L, 35455L)).isEmpty();
        assertThat(adapter.getPrecioAplicable(OffsetDateTime.parse("2019-01-01T00:00:00Z"), 1L, 35455L)).isEmpty();
    }

    @Test
    void normalizaLaFechaAUtcAntesDeConsultar() {
        assertThat(adapter.getPrecioAplicable(OffsetDateTime.parse("2020-06-14T20:00:00+02:00"), 1L, 35455L))
                .hasValueSatisfying(p -> assertThat(p.getPriceList()).isEqualTo(2));
    }
}