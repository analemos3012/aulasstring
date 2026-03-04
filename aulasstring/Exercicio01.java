package aulasstring;

public class Exercicio01 {

	public static void main(String[] args) {

		String todosEspacos = " tedro tescava o teixe no tear";
		String tiraEspacos = todosEspacos.replaceAll("t", "p");

		System.out.println("Antes: " + todosEspacos + " Depois: " + tiraEspacos);

	}

}
