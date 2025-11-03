import java.util.Scanner;
import java.util.Random;

public class ContaBancaria {
    public static void main(String[] args) {
        Scanner teclado = new Scanner (System.in);
        Random random = new Random();

        System.out.println("*********************************");
        System.out.println("Bem vindo ao Banco Virtual JAVA+");
        System.out.println("*********************************");
        System.out.println("Digite seu nome: ");
        String nome = teclado.nextLine();

        String tipoConta = "Corrente";
        double saldo = 100 + random.nextDouble() * (5000 - 100);
        boolean continuar = true;

        System.out.println(String.format("""
                *****************************
                 Dados iniciais do cliente:
                
                Nome:           %s
                Tipo conta:     %s
                Saldo inicial:  %.2f
                ******************************""", nome, tipoConta, saldo));



        while(continuar){
            System.out.println("""
                Operações
                
                1- Consultar saldos
                2- Receber valor
                3- Sacar/Transferir valor
                4- Sair
                
                Digite a opção desejada: """);
            int opcaoCliente = teclado.nextInt();

            if (opcaoCliente==1){
                System.out.println(String.format("O saldo atual é R$ %.2f\n", saldo));
            } else if (opcaoCliente==2){
                System.out.println("Informe o valor a receber: ");
                double receberValor = teclado.nextDouble();
                saldo += receberValor;
                System.out.println(String.format("Saldo atualizado R$ %.2f\n", saldo));
            } else if (opcaoCliente==3){
                System.out.println("Informe o valor a ser transferido: ");
                double transferirValor = teclado.nextDouble();
                if (transferirValor>saldo){
                    System.out.println("Não há saldo suficiente para fazer a transferência.\n");
                } else {
                    saldo -= transferirValor;
                    System.out.println(String.format("Saldo atualizado R$ %.2f\n", saldo));
                }
            } else if (opcaoCliente==4){
                continuar=false;
            } else {
                System.out.println("Opção invalida! Tente novamente.\n");
            }
        }
        teclado.close();
    }
}
