import java.util.ArrayList;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner read = new Scanner(System.in);
        ArrayList<ContaBancaria> contasb = new ArrayList<>();
        ArrayList<ContaPoupanca> contasp = new ArrayList<>();

        double taxaJuros = 1.2;
        boolean choice = true;

        System.out.println("Sistema de banco");

        do {
            System.out.printf(
                    "\nDigite a operação a ser realizada:\n" +
                            "1 - Abrir conta Bancária\n" +
                            "2 - Abrir conta Poupança\n" +
                            "3 - Ver saldo na conta\n" +
                            "4 - Depositar valor\n" +
                            "5 - Sacar valor\n" +
                            "6 - Simular juros\n" +
                            "7 - Sair\n"
            );
            int escolha = read.nextInt();

            if (escolha == 1 || escolha == 2) {
                System.out.printf("Digite o nome do titular da conta: ");
                String titular = read.next();
                System.out.printf("Digite a senha de acesso da conta: ");
                String numeroConta = read.next();
                System.out.printf("Digite o saldo a ser depositado na conta: ");
                double saldo = read.nextDouble();

                switch (escolha) {
                    case 1:
                        ContaBancaria conta1 = new ContaBancaria(titular, numeroConta, saldo);
                        contasb.add(conta1);
                        break;
                    case 2:
                        System.out.printf("O banco tem uma taxa fixa de juros de 1.2%% ao mês\n");
                        ContaPoupanca conta2 = new ContaPoupanca(titular, numeroConta, saldo, taxaJuros);
                        contasp.add(conta2);
                        break;
                }
            }
            else if (escolha == 3) {
                System.out.printf("Digite o tipo da conta(1- Bancária, 2- Poupança): ");
                int escolha2 = read.nextInt();
                boolean encontrado = false;

                switch (escolha2) {
                    case 1:
                        System.out.printf("Digite o nome do titular da conta: ");
                        String titularConta1 = read.next();
                        System.out.printf("Digite a senha da conta: ");
                        String senhaConta1 = read.next();

                        for (ContaBancaria c : contasb) {
                            if (c.getTitular().equals(titularConta1) && c.getNumeroConta().equals(senhaConta1)) {
                                System.out.println("Saldo: " + c.getSaldo());
                                encontrado = true;
                                break;
                            }
                        }
                        break;
                    case 2:
                        System.out.printf("Digite o nome do titular da conta: ");
                        String titularConta2 = read.next();
                        System.out.printf("Digite a senha da conta: ");
                        String senhaConta2 = read.next();

                        for (ContaPoupanca c : contasp) {
                            if (c.getTitular().equals(titularConta2) && c.getNumeroConta().equals(senhaConta2)) {
                                System.out.println("Saldo: " + c.getSaldo());
                                encontrado = true;
                                break;
                            }
                        }
                        break;
                }
                if (!encontrado) {
                    System.out.println("Titular ou senha incorretos!");
                }
            }
            else if (escolha == 4) {
                System.out.printf("Digite o tipo da conta(1- Bancária, 2- Poupança): ");
                int escolha3 = read.nextInt();
                boolean encontrado = false;

                switch (escolha3) {
                    case 1:
                        System.out.printf("Digite o nome do titular da conta: ");
                        String titularConta1 = read.next();
                        System.out.printf("Digite a senha da conta: ");
                        String senhaConta1 = read.next();
                        System.out.printf("Digite o valor a ser depositado: ");
                        double depositoConta1 = read.nextDouble();

                        for (ContaBancaria c : contasb) {
                            if (c.getTitular().equals(titularConta1) && c.getNumeroConta().equals(senhaConta1)) {
                                c.setSaldo(c.getSaldo() + depositoConta1);
                                System.out.printf("Valor depositado com sucesso! Saldo atual: %.2f\n", c.getSaldo());
                                encontrado = true;
                                break;
                            }
                        }
                        break;
                    case 2:
                        System.out.printf("Digite o nome do titular da conta: ");
                        String titularConta2 = read.next();
                        System.out.printf("Digite a senha da conta: ");
                        String senhaConta2 = read.next();
                        System.out.printf("Digite o valor a ser depositado: ");
                        double depositoConta2 = read.nextDouble();

                        for (ContaPoupanca c : contasp) {
                            if (c.getTitular().equals(titularConta2) && c.getNumeroConta().equals(senhaConta2)) {
                                c.setSaldo(c.getSaldo() + depositoConta2);
                                System.out.printf("Valor depositado com sucesso! Saldo atual: %.2f\n", c.getSaldo());
                                encontrado = true;
                                break;
                            }
                        }
                        break;
                }
                if (!encontrado) {
                    System.out.println("Titular ou senha incorretos!");
                }
            }
            else if (escolha == 5) {
                System.out.printf("Digite o tipo da conta(1- Bancária, 2- Poupança): ");
                int escolha4 = read.nextInt();
                boolean encontrado = false;

                switch (escolha4) {
                    case 1:
                        System.out.printf("Digite o nome do titular da conta: ");
                        String titularConta1 = read.next();
                        System.out.printf("Digite a senha da conta: ");
                        String senhaConta1 = read.next();
                        System.out.printf("Digite o valor a ser sacado: ");
                        double saqueConta1 = read.nextDouble();

                        for (ContaBancaria c : contasb) {
                            if (c.getTitular().equals(titularConta1) && c.getNumeroConta().equals(senhaConta1)) {
                                c.setSaldo(c.getSaldo() - saqueConta1);
                                System.out.printf("Valor sacado com sucesso! Saldo atual: %.2f\n", c.getSaldo());
                                encontrado = true;
                                break;
                            }
                        }
                        break;
                    case 2:
                        System.out.printf("Digite o nome do titular da conta: ");
                        String titularConta2 = read.next();
                        System.out.printf("Digite a senha da conta: ");
                        String senhaConta2 = read.next();
                        System.out.printf("Digite o valor a ser sacado: ");
                        double saqueConta2 = read.nextDouble();

                        for (ContaPoupanca c : contasp) {
                            if (c.getTitular().equals(titularConta2) && c.getNumeroConta().equals(senhaConta2)) {
                                c.setSaldo(c.getSaldo() - saqueConta2);
                                System.out.printf("Valor sacado com sucesso! Saldo atual: %.2f\n", c.getSaldo());
                                encontrado = true;
                                break;
                            }
                        }
                        break;
                }
                if (!encontrado) {
                    System.out.println("Titular ou senha incorretos!");
                }
            }
            else if (escolha == 7) {
                System.out.println("Encerrando o programa...");
                choice = false;
            }
            else if (escolha == 6){
                System.out.printf("Digite o tipo da conta(1- Bancária, 2- Poupança): ");
                int escolha4 = read.nextInt();
                boolean encontrado = false;

                System.out.printf("Digite o nome do titular da conta: ");
                String titularConta1 = read.next();
                System.out.printf("Digite a senha da conta: ");
                String senhaConta1 = read.next();
                System.out.printf("Digite por quanto tempo em meses você quer simular o valor na sua conta poupança: ");
                int tempoConta1 = read.nextInt();

                for (ContaPoupanca c : contasp) {
                    if (c.getTitular().equals(titularConta1) && c.getNumeroConta().equals(senhaConta1)) {
                        c.renderJuros();
                        encontrado = true;
                        break;
                    }
                }

            }

        } while (choice);

        read.close();
    }
}