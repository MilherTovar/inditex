package inditex.com.prueba.adapter.out.persistence.entity;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;

import java.math.BigDecimal;
import java.time.LocalDateTime;

@Entity
@Table(name = "PRICES")
@Getter
@Setter
public class PrecioEntity {
    @Id @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    @Column(name = "BRAND_ID", nullable = false)   private Long brandId;
    @Column(name = "START_DATE", nullable = false) private LocalDateTime fechaInicial;
    @Column(name = "END_DATE", nullable = false)   private LocalDateTime fechaFinal;
    @Column(name = "PRICE_LIST", nullable = false) private Integer priceList;
    @Column(name = "PRODUCT_ID", nullable = false) private Long productId;
    @Column(name = "PRIORITY", nullable = false)   private Integer prioridad;
    @Column(name = "PRICE", nullable = false, precision = 12, scale = 2) private BigDecimal precio;
    @Column(name = "CURR", nullable = false, length = 3) private String currency;
}
