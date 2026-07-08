# Sistema de Consulta e Score de Crédito

Projeto de estudo em Java aplicando os 4 pilares da Programação Orientada a Objetos.

## O que o projeto faz

Simula um sistema simplificado de análise de crédito, calculando um score (0 a 1000)
para clientes Pessoa Física e Pessoa Jurídica, com base em renda/faturamento e
histórico de inadimplência.

## Conceitos de OOP aplicados

- **Encapsulamento**: atributos protegidos e acessados apenas via métodos controlados.
- **Abstração**: quem usa `ClienteCredito` não precisa saber os detalhes de cálculo
  de score de cada subtipo, apenas chama `calcularScore()`.
- **Herança**: `ClientePessoaFisica` e `ClienteEmpresa` estendem `ClienteCredito`,
  reaproveitando estrutura e validação comuns.
- **Polimorfismo**: `ClienteEmpresa` sobrescreve `calcularScore()` com regra própria;
  ao percorrer uma lista de `ClienteCredito`, cada objeto executa sua própria versão
  do método automaticamente.

## Tratamento de exceptions

Validação de dados no construtor (CPF vazio, renda negativa) lança
`DadosInvalidosException`, uma exception customizada.

## Como rodar

1. Clone o repositório
2. Abra no IntelliJ (ou IDE de sua preferência)
3. Execute a classe `Main`

## Próximos passos

- Testes automatizados com JUnit
- Persistência em banco de dados relacional
