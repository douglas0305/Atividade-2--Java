package CorridaRobos;

import java.util.Scanner;

public class Robojava {
	public static void main(String[] args) {
		System.out.println("***********************************************");
		System.out.println("Aluna: Eduarda Moreira de Oliveira (RA 0024023)");
		System.out.println("Aluno: Douglas de Oliveira Silva (RA 0025349)");
		System.out.println("***********************************************");
		 
		 Scanner scanner = new Scanner(System.in);
		 String nomeR; 
		 int num, i; 
		 
		 System.out.println("Seja bem-vindo ao Campeonato Intergaláctico de Corrida de Robôs!!");
		 System.out.print("\n-> Para começarmos, escolha o nome do seu robô: ");
		 nomeR = scanner.nextLine();
		 System.out.print("\n-> Agora, digite a quantidade de voltas que o seu robo deve dar na pista Intergaláctica: ");
		 num = scanner.nextInt();
		 
		 System.out.println("\nAgora a nossa corrida oficialmente começouuuu!!!");
		 
		 for(i = 1; i <= num; i++) {
			 System.out.println("Robo " + nomeR + " completou a volta " + i + "!");
			 
		 }
		
		 System.out.println("\nCorrida finalizada! Robo " + nomeR + " completou todas as voltas!");
		 
		scanner.close();
	}
}