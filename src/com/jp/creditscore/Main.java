
import java.util.ArrayList;
import java.util.Collections;

public  class Main {
    public static void main(String[] args) {
    ClientePessoaFisica pf1 = new ClientePessoaFisica("Max","111.111.111-11", 6000.00);
    ClientePessoaFisica pf2 = new ClientePessoaFisica("Dennis", "222.222.222-22", 1500.00);
       ClienteEmpresa pj1 = new ClienteEmpresa("RK Solutions", "11.111.111/0001-11",10000.00, 2000000.00);
       ClienteEmpresa pj2 = new ClienteEmpresa("Loja Pequena", "22.222.222/0001-22", 3000.00, 50000.00);
        pf2.setHistorioInadimplencia(true); // SIMULA CLIENTE INADIMPLENTE

        ArrayList<ClienteCredito> clienteCredito = new ArrayList<>();
        clienteCredito.add(pf1);
        clienteCredito.add(pf2);
        clienteCredito.add(pj1);
        clienteCredito.add(pj2);


        for (ClienteCredito c : clienteCredito) {
            int score = c.calcularScore();
            System.out.println(c.getNome() + " - Score final: " + score);
        }

        try {
            ClienteCredito clienteInvalido = new ClientePessoaFisica("Ramos","", -100.00 );
        } catch (DadosInvalidosException e) {
            System.out.println("Erro ao cadastrar cliente " + e.getMessage());
        }
    }
}