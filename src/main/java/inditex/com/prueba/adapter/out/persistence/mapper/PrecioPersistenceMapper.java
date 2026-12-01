package inditex.com.prueba.adapter.out.persistence.mapper;

import inditex.com.prueba.adapter.out.persistence.entity.PrecioEntity;
import inditex.com.prueba.domain.model.Precio;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;

import java.util.List;

@Mapper(componentModel = "spring")
public interface PrecioPersistenceMapper {

    @Mapping(target = "productoId", source = "productId")
    Precio map(PrecioEntity src);

    List<Precio> map(List<PrecioEntity> src);
}
