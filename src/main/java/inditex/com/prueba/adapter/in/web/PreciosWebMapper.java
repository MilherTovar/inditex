package inditex.com.prueba.adapter.in.web;

import inditex.com.prueba.adapter.in.web.dto.PreciosDTO;
import inditex.com.prueba.domain.model.Precio;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;

import java.time.LocalDateTime;
import java.time.OffsetDateTime;
import java.time.ZoneOffset;

@Mapper(componentModel = "spring")
public interface PreciosWebMapper {

    @Mapping(target = "cadenaId", source = "brandId")
    @Mapping(target = "tarifa", source = "priceList")
    @Mapping(target = "fechaInicioVigencia", source = "fechaInicial")
    @Mapping(target = "fechaFinVigencia", source = "fechaFinal")
    PreciosDTO map(Precio src);

    default OffsetDateTime toOffsetDateTime(LocalDateTime fecha) {
        return fecha == null ? null : fecha.atOffset(ZoneOffset.UTC);
    }
}
