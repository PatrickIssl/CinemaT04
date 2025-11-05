package fag;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Scanner;

import fag.objetos.Poltrona;

public class Principal {

	public static Scanner scanner = new Scanner(System.in);
	private static List<Poltrona> sala = new ArrayList<>();
	public static final String RESET = "\u001B[0m"; // Reseta para a cor padrão
	public static final String RED = "\u001B[31m";
	public static final String CIANO = "\u001B[36m";

	public static void main(String[] args) {
		popularLista();
		mostrarMenu();
	}

	private static void mostrarMenu() {
		int escolha = 0;
		do {
			System.out.println("\n---------Menu---------");
			System.out.println("1 - Consultar poltronas");
			System.out.println("2 - Reservar poltrona");
			System.out.println("3 - Reiniciar reservas");
			System.out.println("4 - Remover reserva");
			System.out.println("0 - Sair");
			escolha = scanner.nextInt();
			scanner.nextLine();
			validarEscolha(escolha);
		} while (escolha != 0);
	}

	private static void validarEscolha(int escolha) {
		switch (escolha) {
		case 4:
			removerReserva();
			break;
		case 3:
			reiniciarReservas();
			break;
		case 2:
			reservarPoltrona();
			break;
		case 1:
			consultarPoltronas();
			break;
		case 0:
			System.out.println("Sistema encerrado! \nMuito obrigado por utilizar!");
			break;

		default:
			break;
		}

	}

	private static void removerReserva() {
		System.out.println("\nSelecione uma entre as poltronas ocupadas: ");
		consultarPoltronas();
		int escolha = scanner.nextInt();
		scanner.nextLine();
		if (escolha > sala.size() || escolha <= 0) {
			System.out.println("Selecione uma opção válida!");
			removerReserva();
		} else if (!sala.get(escolha - 1).isStatus()) {
			System.out.println("Poltrona está livre!");
			removerReserva();
		} else {
			System.out.println("Poltrona liberada com sucesso!");
			sala.get(escolha - 1).alterarStatus();
		}
	}

	private static void reiniciarReservas() {
		System.out.println("Você realmente deseja limpar as reservas? \n1 - sim\n2 - não");
		int escolha = scanner.nextInt();
		scanner.nextLine();
		if(escolha == 1) {
			for (Poltrona poltrona : sala) {
				if(poltrona.isStatus()) {
					poltrona.alterarStatus();
				}
			}
			System.out.println("Sistema reiniciado com sucesso!");
		}
		
	}

	private static void reservarPoltrona() {

		System.out.println("\nSelecione uma entre as poltronas disponiveis: ");
		consultarPoltronas();
		int escolha = scanner.nextInt();
		scanner.nextLine();
		if (escolha > sala.size() || escolha <= 0) {
			System.out.println("Selecione uma opção válida!");
			reservarPoltrona();
		} else if (sala.get(escolha - 1).isStatus()) {
			System.out.println("Poltrona está ocupado!");
			reservarPoltrona();
		} else {
			desenharTicket(escolha);
			sala.get(escolha - 1).alterarStatus();
		}
	}

	private static void consultarPoltronas() {
		int contador = 0;
		for (Poltrona poltrona : sala) {

			if (poltrona.isStatus()) {
				System.out.printf(RED);
			} else {
				System.out.printf(CIANO);
			}

			if (contador == 10) {
				System.out.println("");
				contador = 0;
			}
			if (poltrona.getNumeracao() < 10) {
				System.out.printf("0");
			}
			if (poltrona.getNumeracao() < 100) {
				System.out.printf("0");
			}
			System.out.printf("%d ", poltrona.getNumeracao());
			contador++;
			System.out.printf(RESET);
		}
	}

	private static void popularLista() {
		for (int i = 1; i <= 100; i++) {
			Poltrona poltrona = new Poltrona(i);
			sala.add(poltrona);
		}
	}
	
	private static void desenharTicket(int poltrona) {
		String zeros = ""+poltrona;
		if(poltrona < 10) {
			zeros = "  "+ poltrona;
		}else if(poltrona < 100) {
			zeros = " "+ poltrona;
		}
		
		System.out.println(CIANO);
		System.out.println("----------------------------------------------------------------------");
		System.out.println("|  Filme:"+RED+" O senhor dos aneis e a sociedade do anel "+CIANO+"                  |");
		System.out.println("|  Ingresso: "+RED+"Inteiro "+CIANO+"                                                |");
		System.out.println("|  Horário: "+RED+"05/11/2025 - 19:30 "+CIANO+"                                      |");
		System.out.println("|  Poltrona: "+RED+zeros+CIANO+"                                                     |");
		System.out.println("|                                                                    |");
		System.out.println("|                                                                    |");
		System.out.println("|                                                                    |");
		System.out.println("|--------------------------------------------------------------------|");
		System.out.println("|                                                     Total:"+RED+"35,00"+CIANO+"    |");
		System.out.println("|                                                                    |");
		System.out.println("----------------------------------------------------------------------");
		System.out.println(RESET);
	}

}
