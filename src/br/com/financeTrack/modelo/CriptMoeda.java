package br.com.financeTrack.modelo;

import java.math.BigDecimal;
import java.math.RoundingMode;

public class CriptMoeda extends Ativo implements Tributavel {
    public CriptMoeda(String ticker, String nome, int quantidade, BigDecimal precoCompra) {
        super(ticker, nome, quantidade, precoCompra);
    }

    @Override
    public BigDecimal calcularValorAtual(BigDecimal precoMercado) {
        return precoMercado.multiply(new BigDecimal(getQuantidade()));
    }

    @Override
    public BigDecimal calcularImposto(BigDecimal lucro) {
        if (lucro.compareTo(BigDecimal.ZERO) <= 0) {
            return BigDecimal.ZERO;
        }
        return lucro.multiply(new BigDecimal("0.22")).setScale(2, RoundingMode.HALF_UP);
    }
}
