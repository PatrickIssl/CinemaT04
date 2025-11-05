package fag.objetos;

import java.util.Scanner;

import fag.Principal;

public class Poltrona {

	private int numeracao;
	private boolean status;

    
	public Poltrona() {
		status = false;
	}
	
	public Poltrona(int numeracao) {
		status = false;
		this.numeracao = numeracao;
	}

	public int getNumeracao() {
		return numeracao;
	}

	public void setNumeracao(int numeracao) {
		if(numeracao > 0) {
			this.numeracao = numeracao;
		}else {
			System.out.println("Informe uma numeração válida! ");
			int escolha = Principal.scanner.nextInt();
			Principal.scanner.nextLine();
			setNumeracao(escolha);
		}
	}

	public boolean isStatus() {
		return status;
	}

	public void alterarStatus() {
		status = !status;
	}
	
	
	
	

}
