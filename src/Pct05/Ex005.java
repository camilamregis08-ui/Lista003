package Pct05;

import java.util.Scanner;

public class Ex005 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		
		
		Scanner receba = new Scanner(System.in);
		int dia;
		System.out.println("Digite um numero para o dia da semana ");
		dia = receba.nextInt();
		
		switch (dia) {
		case 1:
			System.out.println(" Domingo é Fim de smana");
			break;
		case 2:
			System.out.println("Segunda é dia útil");
			break;
		case 3:
			System.out.println("Terça é dia útil");
			break;
		case 4:
			System.out.println("Quarta é dia útil ");
			break;
		case 5:
			System.out.println("Quinta é dia útil ");
			break;
		case 6:
			System.out.println("Sexta é dia útil ");
			break;

		case 7:
			System.out.println("Sabado é fim de semana ");
			break;
		
		
		
		}
		
		

	}

}
