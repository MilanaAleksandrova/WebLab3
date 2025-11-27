package org.milana.weblab3.beans;

import lombok.*;
import java.io.Serializable;
import java.math.BigDecimal;

import jakarta.inject.Named;
import jakarta.enterprise.context.ApplicationScoped;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Named("coordinates")
@ApplicationScoped
public class Coordinates implements Serializable {
    private BigDecimal x;
    private BigDecimal y;
    private BigDecimal r;

    @ToString.Exclude
    private final BigDecimal[] rValues= {BigDecimal.valueOf(1),BigDecimal.valueOf(2),
            BigDecimal.valueOf(3),
            BigDecimal.valueOf(4),
            BigDecimal.valueOf(5)};

    @ToString.Exclude
    private final BigDecimal[] xValues= {BigDecimal.valueOf(-4),BigDecimal.valueOf(-3),
            BigDecimal.valueOf(-2), BigDecimal.valueOf(-1), BigDecimal.valueOf(0),
            BigDecimal.valueOf(1), BigDecimal.valueOf(2), BigDecimal.valueOf(3),
            BigDecimal.valueOf(4), BigDecimal.valueOf(5)};
}
