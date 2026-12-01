package inditex.com.prueba.adapter.in.web;

import inditex.com.prueba.PruebaApplication;
import inditex.com.prueba.application.port.in.PrecioUseCase;
import inditex.com.prueba.domain.model.Precio;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.WebMvcTest;
import org.springframework.context.annotation.Import;
import org.springframework.test.context.ContextConfiguration;
import org.springframework.test.context.bean.override.mockito.MockitoBean;
import org.springframework.test.web.servlet.MockMvc;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.time.OffsetDateTime;
import java.util.Optional;

import static org.hamcrest.Matchers.closeTo;
import static org.hamcrest.Matchers.startsWith;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.verifyNoInteractions;
import static org.mockito.Mockito.when;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.content;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.jsonPath;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

@WebMvcTest(controllers = PreciosController.class)
@ContextConfiguration(classes = PruebaApplication.class)
@Import(PreciosWebMapperImpl.class)
class PreciosControllerTest {

    private static final String URL = "/api/precio/busquedaPrecios";
    private static final String FECHA = "2020-06-14T16:00:00Z";

    @Autowired
    private MockMvc mockMvc;

    @MockitoBean
    private PrecioUseCase precioUseCase;

    @Test
    void devuelve200ConLosDatosDeLaTarifaAplicable() throws Exception {
        Precio precio = Precio.builder()
                .brandId(1L)
                .productoId(35455L)
                .priceList(2)
                .prioridad(1)
                .fechaInicial(LocalDateTime.of(2020, 6, 14, 15, 0))
                .fechaFinal(LocalDateTime.of(2020, 6, 14, 18, 30))
                .precio(new BigDecimal("25.45"))
                .currency("EUR")
                .build();
        when(precioUseCase.getPrecioAplicable(OffsetDateTime.parse(FECHA), 1L, 35455L))
                .thenReturn(Optional.of(precio));

        mockMvc.perform(get(URL)
                        .param("fechaAplicacion", FECHA)
                        .param("cadenaId", "1")
                        .param("productoId", "35455"))
                .andExpect(status().isOk())
                .andExpect(content().contentTypeCompatibleWith("application/json"))
                .andExpect(jsonPath("$.productoId").value(35455))
                .andExpect(jsonPath("$.cadenaId").value(1))
                .andExpect(jsonPath("$.tarifa").value(2))
                .andExpect(jsonPath("$.precio").value(closeTo(25.45, 0.001)))
                .andExpect(jsonPath("$.fechaInicioVigencia").value(startsWith("2020-06-14T15:00")))
                .andExpect(jsonPath("$.fechaFinVigencia").value(startsWith("2020-06-14T18:30")));

        verify(precioUseCase).getPrecioAplicable(OffsetDateTime.parse(FECHA), 1L, 35455L);
    }

    @Test
    void devuelve404SiNoHayTarifaAplicable() throws Exception {
        when(precioUseCase.getPrecioAplicable(OffsetDateTime.parse(FECHA), 1L, 99999L))
                .thenReturn(Optional.empty());

        mockMvc.perform(get(URL)
                        .param("fechaAplicacion", FECHA)
                        .param("cadenaId", "1")
                        .param("productoId", "99999"))
                .andExpect(status().isNotFound());

        verify(precioUseCase).getPrecioAplicable(OffsetDateTime.parse(FECHA), 1L, 99999L);
    }

    @Test
    void devuelve400SiFaltaUnParametroObligatorio() throws Exception {
        mockMvc.perform(get(URL)
                        .param("cadenaId", "1")
                        .param("productoId", "35455"))
                .andExpect(status().isBadRequest());

        verifyNoInteractions(precioUseCase);
    }

    @Test
    void devuelve400SiLaFechaNoTieneFormatoValido() throws Exception {
        mockMvc.perform(get(URL)
                        .param("fechaAplicacion", "no-es-una-fecha")
                        .param("cadenaId", "1")
                        .param("productoId", "35455"))
                .andExpect(status().isBadRequest());

        verifyNoInteractions(precioUseCase);
    }

    @Test
    void devuelve400SiUnIdentificadorNoEsNumerico() throws Exception {
        mockMvc.perform(get(URL)
                        .param("fechaAplicacion", FECHA)
                        .param("cadenaId", "abc")
                        .param("productoId", "35455"))
                .andExpect(status().isBadRequest());

        verifyNoInteractions(precioUseCase);
    }
}