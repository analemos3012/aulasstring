package aulasstring;

import java.util.Scanner;

public class Exercicio04 {

	public static void main(String[] args) {
		Scanner ler = new Scanner(System.in);

		System.out.println("Digite uma string: ");
		String frase = ler.nextLine();

		// Imprimir o tamanho da straing
		System.out.println("Ramanho da string: " + frase.length());

		// Obter o caractere na posição informada pelo usuario
		System.out.println("Digite a posição do caractere que deseja obter: ");
		int posicao = ler.nextInt();
		char caractere = frase.charAt(posicao);
		System.out.println("Caractere na posição " + posicao + ": " + caractere);

		// Verificar se a string é igual a "Olá, mundo!"
		boolean igual = frase.equals("Olá, mundo!");
		System.out.println("A string é igual a 'Olá, mundo!'? " + igual);

		ler.close();

	}

}
