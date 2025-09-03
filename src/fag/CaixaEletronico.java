// Leonardo Filipake Pabis
// Igor Vinicius Smanhoto

package fag;

import java.util.Scanner;

public class CaixaEletronico {

	public static void main(String[] args) {

		Scanner sc = new Scanner(System.in);
		double saldo = 0;
		int escolha = 0;
		menu();
		while (escolha != 4) {
			escolha = sc.nextInt();
			sc.nextLine();
			if (escolha == 1) {
				consultarSaldo(saldo);
			} else if (escolha == 2) {
				saldo += depositar();
			} else if (escolha == 3) {

				saldo -= sacar(saldo);

			} else if (escolha == 4) {
				System.out.println("Saindo do sistema\n");
				break;
			} else {
				System.out.println("\nOpção inválida\n");
				voltarAoMenu();
			}

		}

		sc.close();
	}

	public static void menu() {
		System.out.println("Boa noite! Escolha sua opção\n");
		System.out.println("1 - Consultar saldo\n2 - Depositar dinheiro\n3 - Sacar dinheiro\n4 - Sair\n");

	}

	public static void consultarSaldo(double saldo) {
		Scanner sc = new Scanner(System.in);
		System.out.println("Seu saldo: " + saldo);
		voltarAoMenu();
	}

	public static double depositar() {
		Scanner sc = new Scanner(System.in);
		System.out.println("Digite o valor que você quer depositar:\n");
		double deposito = sc.nextDouble();
		sc.nextLine();
		if (deposito <= 0) {
			System.out.println("\nErro, valor impróprio\n");
			voltarAoMenu();
			return 0;
		} else {
			voltarAoMenu();
			return deposito;
		}

	}

	public static double sacar(double saldo) {
		Scanner sc = new Scanner(System.in);
		System.out.println("Qual a quantidade que gostaria de sacar ? ");
		double saque = sc.nextDouble();
		sc.nextLine();
		if (saque > saldo) {
			System.out.println("Valor maior do que saldo!\nSaldo insuficiente");
			voltarAoMenu();
			return 0;
		} else if (saque <= 0) {
			System.out.println("Valor impróprio!");
			voltarAoMenu();
			return 0;
		} else {

			voltarAoMenu();
			return saque;
		}

	}

	public static void voltarAoMenu() {
		Scanner sc = new Scanner(System.in);
		System.out.println("\nAperte enter para voltar ao menu\n");
		sc.nextLine();
		menu();
	}

}