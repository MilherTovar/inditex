package inditex.com.prueba.adapter.out.persistence.springdata;

import inditex.com.prueba.adapter.out.persistence.entity.PrecioEntity;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.time.LocalDateTime;
import java.util.Optional;

@Repository
public interface PrecioJpaRepository extends JpaRepository<PrecioEntity, Integer> {

    Optional<PrecioEntity>
    findFirstByBrandIdAndProductIdAndFechaInicialLessThanEqualAndFechaFinalGreaterThanEqualOrderByPrioridadDescFechaInicialDesc(
            Long brandId, Long productId, LocalDateTime fecha, LocalDateTime mismaFecha);
}
