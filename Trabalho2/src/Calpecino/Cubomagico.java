package Calpecino;

import java.util.Scanner;
import java.util.Random;

public class Cubomagico {
	public static void main(String[] args) {
		System.out.println("***********************************************");
		System.out.println("Aluna: Eduarda Moreira de Oliveira (RA 0024023)");
		System.out.println("Aluno: Douglas de Oliveira Silva (RA 0025349)");
		System.out.println("***********************************************");
		 
		 Scanner scanner = new Scanner(System.in);
		 Random random = new Random();
		 int numC = random.nextInt(5) + 1; 
		 int num; 
		 
		 System.out.println("Seja bem-vindo, mero mortal! Sou um mágico e guardo um grande segredo... Eu escolhi um número secreto! \nTente adivinhar... mas cuidado: enquanto errar o feitiço continuará!");
		 	System.out.println("Para desvenda-lo você precisa tentar acertar o número certo, escolha um número entre 1 e 5:");
		 	num = scanner.nextInt();

		 	 while (num != numC) {
		            System.out.println("Hahaha. Você errou, mero mortal! Tente novamente:");
		            num = scanner.nextInt(); 
		        }

		        System.out.println("Parabéns, mortal! Você descobriu o número mágico!");
		        
		 scanner.close();
	}

}
