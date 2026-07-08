public class ClienteCredito {
    private String nome;
    private String cpf;
    private  double renda;
    boolean historicoInadimplencia;



    public ClienteCredito(String nome, String cpf, double renda) {
        if (cpf == null || cpf.isEmpty()) {
            throw new DadosInvalidosException("CPF inválido");
        }
        if(renda < 0) {
            throw new DadosInvalidosException("Renda não pode ser negativa");
        }
        this.nome = nome;
        this.cpf = cpf;
        this.renda = renda;
    }

    public String getNome() {
        return nome;
    }

    public String getCpf() {
        return cpf;
    }

    public double getRenda() {
        return renda;
    }

    public boolean isHistorioInadimplencia() {
        return historicoInadimplencia;
    }
    public void setHistorioInadimplencia(boolean historioInadimplencia) {
        this.historicoInadimplencia = historioInadimplencia;
    }



    public int calcularScore() {
        int score = 500;

        if (this.renda >= 5000.00) {
            score += 200;
        } else if (this.renda >= 2000.00 && this.renda < 5000.00) {
            score += 0;
        } else if (this.renda < 2000.00) {
            score += 0;
        }

        if (historicoInadimplencia) {
            score -= 300;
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
