import java.util.ArrayList;
import java.util.Scanner;

class Colaborador {
    int numeroRegistro;
    String nomeCompleto;
    String tipoVinculo; 
    double salarioFixo;
    double valorAdicional; 
    double salarioFinal;

    public Colaborador(int numeroRegistro, String nomeCompleto, String tipoVinculo, double salarioFixo, double valorAdicional, double salarioFinal) {
        this.numeroRegistro = numeroRegistro;
        this.nomeCompleto = nomeCompleto;
        this.tipoVinculo = tipoVinculo;
        this.salarioFixo = salarioFixo;
        this.valorAdicional = valorAdicional;
        this.salarioFinal = salarioFinal;
    }

    public void exibirDados() {
        System.out.println("Nome: " + this.nomeCompleto);
        System.out.println("Matricula: " + this.numeroRegistro);
        System.out.println("Salario Fixo: " + this.salarioFixo);
        
        if (this.tipoVinculo.equals("Padrao")) {
            System.out.println("Extras: " + this.valorAdicional);
        } else if (this.tipoVinculo.equals("Comissionado")) {
            System.out.println("Comissao: " + this.valorAdicional);
        } else if (this.tipoVinculo.equals("Producao")) {
            System.out.println("Produtividade: " + this.valorAdicional);
        }
        
        System.out.println("Salario final: " + this.salarioFinal);
        System.out.println();
    }
}

public class SistemaGeral {
    private static final double SALARIO_FIXO_CONSTANTE = 1500.00;

    public static void main(String[] args) {
        Scanner ler = new Scanner(System.in);
        ArrayList<Colaborador> listaDeColaboradores = new ArrayList<>();
        int opcao = -1; 

        while (opcao != 0) {
            System.out.println("\n=== SISTEMA DE FOLHA DE PAGAMENTO ===");
            System.out.println("1 - Cadastrar Funcionario Padrao");
            System.out.println("2 - Cadastrar Funcionario Comissionado");
            System.out.println("3 - Cadastrar Funcionario Producao");
            System.out.println("4 - Gerar Folha de Pagamento");
            System.out.println("0 - Sair do Programa");
            System.out.print("Escolha uma opcao: ");
            opcao = ler.nextInt();
            ler.nextLine(); 

            switch (opcao) {
                case 1:
                    System.out.print("Nome: ");
                    String nomePadrao = ler.nextLine();
                    
                    int matPadrao = -1;
                    while (matPadrao < 0) {
                        System.out.print("Matricula: ");
                        matPadrao = ler.nextInt();
                        if (matPadrao < 0) System.out.println("Erro: A matricula nao pode ser negativa!");
                    }
                    
                    listaDeColaboradores.add(new Colaborador(matPadrao, nomePadrao, "Padrao", SALARIO_FIXO_CONSTANTE, 0.0, SALARIO_FIXO_CONSTANTE));
                    System.out.println("Funcionario Padrao cadastrado com sucesso!");
                    break;

                case 2:
                    System.out.print("Nome: ");
                    String nomeComissionado = ler.nextLine();
                    
                    int matComissionado = -1;
                    while (matComissionado < 0) {
                        System.out.print("Matricula: ");
                        matComissionado = ler.nextInt();
                        if (matComissionado < 0) System.out.println("Erro: A matricula nao pode ser negativa!");
                    }

                    double vendas = -1;
                    while (vendas < 0) {
                        System.out.print("Informe valor das vendas: ");
                        vendas = ler.nextDouble();
                        if (vendas < 0) System.out.println("Erro: O valor das vendas nao pode ser negativo!");
                    }

                    double comissaoPercentual = -1;
                    while (comissaoPercentual < 0) {
                        System.out.print("Informe comissao percentual: ");
                        comissaoPercentual = ler.nextDouble();
                        if (comissaoPercentual < 0) System.out.println("Erro: O percentual nao pode ser negativo!");
                    }

                    double valorComissao = (vendas * comissaoPercentual) / 100.0;
                    double salarioComissao = SALARIO_FIXO_CONSTANTE + valorComissao;

                    listaDeColaboradores.add(new Colaborador(matComissionado, nomeComissionado, "Comissionado", SALARIO_FIXO_CONSTANTE, valorComissao, salarioComissao));
                    System.out.println("Funcionario Comissionado cadastrado com sucesso!");
                    break;

                case 3:
                    System.out.print("Nome: ");
                    String nomeProducao = ler.nextLine();
                    
                    int matProducao = -1;
                    while (matProducao < 0) {
                        System.out.print("Matricula: ");
                        matProducao = ler.nextInt();
                        if (matProducao < 0) System.out.println("Erro: A matricula nao pode ser negativa!");
                    }

                    int qtdePecas = -1;
                    while (qtdePecas < 0) {
                        System.out.print("Informe qtde de pecas: ");
                        qtdePecas = ler.nextInt();
                        if (qtdePecas < 0) System.out.println("Erro: A quantidade de pecas nao pode ser negativa!");
                    }

                    double valorPeca = -1;
                    while (valorPeca < 0) {
                        System.out.print("Informe valor da peca: ");
                        valorPeca = ler.nextDouble();
                        if (valorPeca < 0) System.out.println("Erro: O valor da peca nao pode ser negativo!");
                    }

                    double valorProducao = qtdePecas * valorPeca;
                    double salarioProducao = SALARIO_FIXO_CONSTANTE + valorProducao;

                    listaDeColaboradores.add(new Colaborador(matProducao, nomeProducao, "Producao", SALARIO_FIXO_CONSTANTE, valorProducao, salarioProducao));
                    System.out.println("Funcionario de Producao cadastrado com sucesso!");
                    break;

                case 4:
                    System.out.println("\n=== GERAR FOLHA DE PAGAMENTO ===");
                    System.out.println("Total de pessoas cadastradas: " + listaDeColaboradores.size());
                    System.out.println();
                    
                    if (listaDeColaboradores.isEmpty()) {
                        System.out.println("Nenhum funcionario cadastrado ainda.");
                    } else {
                        for (Colaborador c : listaDeColaboradores) {
                            c.exibirDados();
                        }
                    }
                    break;

                case 0:
                    System.out.println("Encerrando o processamento... Ate logo!");
                    break;

                default:
                    System.out.println("Opcao invalida! Tente novamente.");
                    break;
            }
        }
        ler.close();
    }
}