package src;

import java.util.Scanner;

class simuladorBanco {
  private String titular;
  private double saldo;

  public simuladorBanco(String titular, double saldoInicial) {
    this.titular = titular;
    this.saldo = saldoInicial;
  }

  public void exibirSaldo() {
    System.out.println("Saldo de " + titular + ": " + saldo);
  }

  public void depositar(double valor) {
    saldo += valor;
    System.out.println("Depósito de " + valor + " realizado.");
  }

  public void sacar(double valor) {
    if (valor > saldo) {
      System.out.println("Saldo insuficiente para saque de " + valor);
    } else {
      saldo -= valor;
      System.out.println("Saque de " + valor + " realizado.");
    }
  }
}

public class main {
  public static void main(String[] args) {
    Scanner sc = new Scanner(System.in);

    System.out.print("Digite o nome do titular: ");
    String nome = sc.nextLine();

    System.out.print("Digite o saldo inicial: ");
    double saldoInicial = sc.nextDouble();

    simuladorBanco conta = new simuladorBanco(nome, saldoInicial);

    int opcao;
    do {
      System.out.println("\n=== MENU BANCO ===");
      System.out.println("1 - Depositar");
      System.out.println("2 - Sacar");
      System.out.println("3 - Consultar saldo");
      System.out.println("0 - Sair");
      System.out.print("Escolha uma opção: ");
      opcao = sc.nextInt();

      switch (opcao) {
        case 1:
          System.out.print("Valor para depósito: ");
          double deposito = sc.nextDouble();
          conta.depositar(deposito);
          break;
        case 2:
          System.out.print("Valor para saque: ");
          double saque = sc.nextDouble();
          conta.sacar(saque);
          break;
        case 3:
          conta.exibirSaldo();
          break;
        case 0:
          System.out.println("Encerrando programa...");
          break;
        default:
          System.out.println("Opção inválida!");
      }
    } while (opcao != 0);

    sc.close();
  }
}
