package br.com.financeTrack.modelo;

import java.math.BigDecimal;

public abstract class Ativo {
    private String ticker;
    private String nome;
    private int quantidade;
    private BigDecimal precoCompra;

    public Ativo(String ticker, String nome, int quantidade, BigDecimal precoCompra) {
        this.ticker = ticker;
        this.nome = nome;
        this.quantidade = quantidade;
        this.precoCompra = precoCompra;
    }

    public abstract BigDecimal calcularValorAtual(BigDecimal precoMercado);

    public String getTicker() {
        return ticker;
    }

    public int getQuantidade() {
        return quantidade;
    }

    public BigDecimal getPrecoCompra() {
        return precoCompra;
    }
}



