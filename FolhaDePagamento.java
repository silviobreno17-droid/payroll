import java.util.ArrayList;
import java.util.Locale;
import java.util.Scanner;

public class FolhaDePagamento {

    // ==========================================
    // CLASSES DO MODELO (POO - INTERNAS)
    // ==========================================

    static class Funcionario {
        protected String nome;
        protected String matricula;
        protected double salarioFixo;

        public Funcionario(String nome, String matricula) {
            this.nome = nome;
            this.matricula = matricula;
            this.salarioFixo = 2000.0;
        }

        public double calcularSalarioFinal() {
            return this.salarioFixo;
        }

        public void exibirDados() {
            System.out.println("Nome: " + nome);
            System.out.println("Matrícula: " + matricula);
            System.out.printf(Locale.US, "Salário Fixo: %.1f\n", salarioFixo);
            System.out.println("Extras: 0.0");
            System.out.printf(Locale.US, "Salário final: %.1f\n", calcularSalarioFinal());
        }
    }

    static class FuncionarioComissionado extends Funcionario {
        private double valorVendas;
        private double percentualComissao;

        public FuncionarioComissionado(String nome, String matricula, double valorVendas, double percentualComissao) {
            super(nome, matricula);
            this.valorVendas = valorVendas;
            this.percentualComissao = percentualComissao;
        }

        @Override
        public double calcularSalarioFinal() {
            double comissao = valorVendas * (percentualComissao / 100.0);
            return this.salarioFixo + comissao;
        }

        @Override
        public void exibirDados() {
            double comissao = valorVendas * (percentualComissao / 100.0);
            System.out.println("Nome: " + nome);
            System.out.println("Matrícula: " + matricula);
            System.out.printf(Locale.US, "Salário Fixo: %.1f\n", salarioFixo);
            // ATUALIZADO: Agora mostra os dados que basearam o cálculo
            System.out.printf(Locale.US, "Valor das Vendas: %.1f\n", valorVendas);
            System.out.printf(Locale.US, "Percentual de Comissão: %.1f%%\n", percentualComissao);
            System.out.printf(Locale.US, "Total Comissão: %.1f\n", comissao);
            System.out.printf(Locale.US, "Salário final: %.1f\n", calcularSalarioFinal());
        }
    }

    static class FuncionarioProducao extends Funcionario {
        private int qtdePecas;
        private double valorPeca;

        public FuncionarioProducao(String nome, String matricula, int qtdePecas, double valorPeca) {
            super(nome, matricula);
            this.qtdePecas = qtdePecas;
            this.valorPeca = valorPeca;
        }

        @Override
        public double calcularSalarioFinal() {
            double produtividade = qtdePecas * valorPeca;
            return this.salarioFixo + produtividade;
        }

        @Override
        public void exibirDados() {
            double produtividade = qtdePecas * valorPeca;
            System.out.println("Nome: " + nome);
            System.out.println("Matrícula: " + matricula);
            System.out.printf(Locale.US, "Salário Fixo: %.1f\n", salarioFixo);
            // ATUALIZADO: Agora mostra os detalhes da produção
            System.out.println("Quantidade de Peças: " + qtdePecas);
            System.out.printf(Locale.US, "Valor por Peça: %.1f\n", valorPeca);
            System.out.printf(Locale.US, "Bônus Produtividade: %.1f\n", produtividade);
            System.out.printf(Locale.US, "Salário final: %.1f\n", calcularSalarioFinal());
        }
    }

    // ==========================================
    // MÉTODO PRINCIPAL COM O MENU INTERATIVO
    // ==========================================
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in).useLocale(Locale.US);
        ArrayList<Funcionario> listaFuncionarios = new ArrayList<>();
        
        int opcao = -1;

        while (opcao != 0) {
            System.out.println("\n============ SISTEMA DE FOLHA ============");
            System.out.println("1 - Cadastrar Funcionário Padrão");
            System.out.println("2 - Cadastrar Funcionário Comissionado");
            System.out.println("3 - Cadastrar Funcionário Producão");
            System.out.println("4 - Gerar Folha de Pagamento");
            System.out.println("0 - Sair do Programa");
            System.out.print("Escolha uma opção: ");
            
            opcao = sc.nextInt();
            sc.nextLine(); 

            switch (opcao) {
                case 1:
                    System.out.println("\n--- 1 - Cadastrar Funcionário Padrão ---");
                    System.out.print("Nome: ");
                    String nomePadrao = sc.nextLine();
                    System.out.print("Matrícula: ");
                    String matPadrao = sc.nextLine();
                    
                    listaFuncionarios.add(new Funcionario(nomePadrao, matPadrao));
                    System.out.println("Funcionário padrão cadastrado com sucesso!");
                    break;

                case 2:
                    System.out.println("\n--- 2 - Cadastrar Funcionário Comissionado ---");
                    System.out.print("Nome: ");
                    String nomeCom = sc.nextLine();
                    System.out.print("Matrícula: ");
                    String matCom = sc.nextLine();
                    System.out.print("Informe valor das vendas: ");
                    double vendas = sc.nextDouble();
                    System.out.print("Informe comissão percentual: ");
                    double comissaoPct = sc.nextDouble();
                    sc.nextLine();
                    
                    listaFuncionarios.add(new FuncionarioComissionado(nomeCom, matCom, vendas, comissaoPct));
                    System.out.println("Funcionário comissionado cadastrado com sucesso!");
                    break;

                case 3:
                    System.out.println("\n--- 3 - Cadastrar Funcionário Produção ---");
                    System.out.print("Nome: ");
                    String nomeProd = sc.nextLine();
                    System.out.print("Matrícula: ");
                    String matProd = sc.nextLine();
                    System.out.print("Informe qtde de peças: ");
                    int qtde = sc.nextInt();
                    System.out.print("Informe valor da peça: ");
                    double valorUnidade = sc.nextDouble();
                    sc.nextLine();
                    
                    listaFuncionarios.add(new FuncionarioProducao(nomeProd, matProd, qtde, valorUnidade));
                    System.out.println("Funcionário de produção cadastrado com sucesso!");
                    break;

                case 4:
                    System.out.println("\n--- 4 - Gerar Folha de Pagamento ---");
                    System.out.println("Total de pessoas cadastradas: " + listaFuncionarios.size());
                    System.out.println("--------------------------------------------------");
                    
                    for (Funcionario f : listaFuncionarios) {
                        f.exibirDados();
                        System.out.println("--------------------------------------------------");
                    }
                    break;

                case 0:
                    System.out.println("\nEncerando o processamento... Até logo!");
                    break;

                default:
                    System.out.println("\nOpção inválida! Selecione uma opção correspondente no menu.");
                    break;
            }
        }

        sc.close();
    }
}