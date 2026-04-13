package Pct10;

import java.util.Scanner;

public class EX010 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		
		
		try (Scanner receba = new Scanner(System.in)) {
			{
				double imc;

				System.out.print("Digite o IMC: ");
				imc = receba.nextDouble();

				if (imc < 18) {
				    System.out.println("Magro");
				} else if (imc <= 25) {
				    System.out.println("Normal");
				} else {
				    System.out.println("Acima do peso");
				}

				}
		}
			
		}



	}


