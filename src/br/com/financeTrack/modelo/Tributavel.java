package br.com.financeTrack.modelo;

import java.math.BigDecimal;

public interface Tributavel {
    BigDecimal calcularImposto(BigDecimal lucro);
}
