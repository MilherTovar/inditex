package inditex.com.prueba.adapter.in.web;

import inditex.com.prueba.PruebaApplication;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.Arguments;
import org.junit.jupiter.params.provider.MethodSource;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.AutoConfigureMockMvc;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.test.web.servlet.MockMvc;

import java.util.stream.Stream;

import static org.junit.jupiter.params.provider.Arguments.arguments;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.jsonPath;
import static org.hamcrest.Matchers.closeTo;
import static org.hamcrest.Matchers.startsWith;

@SpringBootTest(classes = PruebaApplication.class)
@AutoConfigureMockMvc
public class PreciosEndpointIntegrationTest {

    @Autowired
    private MockMvc mockMvc;

    static Stream<Arguments> casosDePrecio() {
        return Stream.of(
                arguments("2020-06-14T10:00:00Z", 1, 35.50,
                        "2020-06-14T00:00", "2020-12-31T23:59"),
                arguments("2020-06-14T16:00:00Z", 2, 25.45,
                        "2020-06-14T15:00", "2020-06-14T18:30"),
                arguments("2020-06-14T21:00:00Z", 1, 35.50,
                        "2020-06-14T00:00", "2020-12-31T23:59"),
                arguments("2020-06-15T10:00:00Z", 3, 30.50,
                        "2020-06-15T00:00", "2020-06-15T11:00"),
                arguments("2020-06-16T21:00:00Z", 4, 38.95,
                        "2020-06-15T16:00", "2020-12-31T23:59")
        );
    }

    @ParameterizedTest
    @MethodSource("casosDePrecio")
    void devuelveLaTarifaAplicable(
            String fecha,
            int tarifa,
            double precio,
            String inicioVigencia,
            String finVigencia
    ) throws Exception {
        mockMvc.perform(get("/api/precio/busquedaPrecios")
                        .param("fechaAplicacion", fecha)
                        .param("cadenaId", "1")
                        .param("productoId", "35455"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.productoId").value(35455))
                .andExpect(jsonPath("$.cadenaId").value(1))
                .andExpect(jsonPath("$.tarifa").value(tarifa))
                .andExpect(jsonPath("$.precio").value(closeTo(precio, 0.001)))
                .andExpect(jsonPath("$.fechaInicioVigencia")
                        .value(startsWith(inicioVigencia)))
                .andExpect(jsonPath("$.fechaFinVigencia")
                        .value(startsWith(finVigencia)));
    }

    @Test
    void devuelve404SiNoHayTarifa() throws Exception {
        mockMvc.perform(get("/api/precio/busquedaPrecios")
                        .param("fechaAplicacion", "2020-06-14T10:00:00Z")
                        .param("cadenaId", "1")
                        .param("productoId", "99999"))
                .andExpect(status().isNotFound());
    }

    @Test
    void devuelve400SiFaltaUnParametro() throws Exception {
        mockMvc.perform(get("/api/precio/busquedaPrecios")
                        .param("cadenaId", "1")
                        .param("productoId", "35455"))
                .andExpect(status().isBadRequest());
    }

    @Test
    void devuelve400SiLaFechaEsInvalida() throws Exception {
        mockMvc.perform(get("/api/precio/busquedaPrecios")
                        .param("fechaAplicacion", "no-es-una-fecha")
                        .param("cadenaId", "1")
                        .param("productoId", "35455"))
                .andExpect(status().isBadRequest());
    }
}
