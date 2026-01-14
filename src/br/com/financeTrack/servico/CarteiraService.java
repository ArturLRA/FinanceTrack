package br.com.financeTrack.servico;

import br.com.financeTrack.modelo.Ativo;
import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.List;

public class CarteiraService {
    private List<Ativo> meusAtivos;

    public CarteiraService() {
        this.meusAtivos = new ArrayList<>();
    }

    public void adicionarAtivo(Ativo ativo) {
        this.meusAtivos.add(ativo);
    }

    public BigDecimal calcularTotalDaCarteira(BigDecimal precoPadraoMercado) {
        BigDecimal total = BigDecimal.ZERO;
        for (Ativo ativo : meusAtivos) {
            total = total.add(ativo.calcularValorAtual(precoPadraoMercado));

        }
        return total;
    }
}
