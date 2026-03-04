package Aula03variaveis;

import java.util.Scanner;

public class Conversor {

	public static void main(String[] args) {
		String nomeVariavel;
		int fahrenheit, celsius, total;
	
	

		Scanner ler = new Scanner(System.in);


		System.out.println("fahrenheit");

		fahrenheit = ler.nextInt();

		total = ((fahrenheit - 32) * 5) / 9;
		System.out.println(total);
		
		

	}

}
