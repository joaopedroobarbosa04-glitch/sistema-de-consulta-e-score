public class ClienteEmpresa extends ClienteCredito {
    private double faturamentoAnual;

    public ClienteEmpresa(String nome, String cnpj, double renda, double faturamentoAnual) {
        super(nome, cnpj, renda);
        this.faturamentoAnual = faturamentoAnual;
    }

    @Override
    public int calcularScore() {
        int score = 400;
        if (faturamentoAnual >= 1000000.00) {
            score += 300;
        } else if (faturamentoAnual >= 100000.00 && faturamentoAnual < 1000000.00) {
            score += 150;
        } else if (faturamentoAnual < 100000.00) {
            score += 0;
        }

        if (isHistorioInadimplencia()) {
            score -= 400;
        }

        if (score > 1000) {
            score = 1000;
        }
        if (score < 0) {
            score = 0;
        }

        return score;
    }
}
