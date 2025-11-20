package XadezEmAcao;

import java.util.Scanner;

class Peca {
    String nome;
    String movimento;

    Peca(String nome, String movimento) {
        this.nome = nome;
        this.movimento = movimento;
    }

    void mostrarMovimento() {
        System.out.println(nome + " se move assim: " + movimento);
    }

    void descrever() {
        System.out.println("Descrição: " + nome + " é uma peça importante do jogo, com o movimento '" + movimento + "'.");
    }
}

public class Xadrez {
	public static void main(String[] args) {
		System.out.println("***********************************************");
		System.out.println("Aluna: Eduarda Moreira de Oliveira (RA 0024023)");
		System.out.println("Aluno: Douglas de Oliveira Silva (RA 0025349)");
		System.out.println("***********************************************");
		 
		 Scanner scanner = new Scanner(System.in);

		Peca rei = new Peca("Rei", "Move-se uma casa em qualquer direção.");
        Peca dama = new Peca("Dama", "Move-se em qualquer direção, quantas casas quiser.");
        Peca bispo = new Peca("Bispo", "Move-se nas diagonais.");
        Peca cavalo = new Peca("Cavalo", "Move-se em 'L', duas casas em uma direção e uma perpendicular.");
        Peca torre = new Peca("Torre", "Move-se na vertical e horizontal.");
        Peca peao = new Peca("Peão", "Move-se uma casa para frente, captura na diagonal.");

        Scanner sc = new Scanner(System.in);

        System.out.println("=== Sistema de Peças de Xadrez ===");
        System.out.println("Escolha uma peça para ver o movimento:");
        System.out.println("1 - Rei");
        System.out.println("2 - Dama");
        System.out.println("3 - Bispo");
        System.out.println("4 - Cavalo");
        System.out.println("5 - Torre");
        System.out.println("6 - Peão");
        System.out.print("Opção: ");
        int opcao = sc.nextInt();

        Peca escolhida = null;

        switch (opcao) {
            case 1: escolhida = rei; break;
            case 2: escolhida = dama; break;
            case 3: escolhida = bispo; break;
            case 4: escolhida = cavalo; break;
            case 5: escolhida = torre; break;
            case 6: escolhida = peao; break;
            default: 
                System.out.println("Opção inválida!");
                System.exit(0);
        }

        System.out.println("\n--- Resultado ---");
        escolhida.mostrarMovimento();

        System.out.println("\nDeseja ver a descrição da peça? (s/n)");
        char resp = sc.next().charAt(0);

        if (resp == 's' || resp == 'S') {
            escolhida.descrever();
        }

        sc.close();
        scanner.close();
    }
	}