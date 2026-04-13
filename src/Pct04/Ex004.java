package Pct04;

import java.util.Scanner;

public class Ex004 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		
		Scanner receba = new Scanner(System.in);
		int Prato = 0;
		int Sobremesa = 0;
		int bebida = 0;
		int option;
		int totaldecalorias = 0;

		System.out.println("Escolha um Prato");
		System.out.println("1- Vegetariano");
		System.out.println("2- Peixe");
		System.out.println("3- Frango");
		System.out.println("4- Carne ");
		Prato = receba.nextInt();

		switch (Prato) {
		case 1:
			totaldecalorias += 180;
			break;
		case 2:
			totaldecalorias += 230;
			break;
		case 3:
			totaldecalorias += 250;
			break;
		case 4:
			totaldecalorias += 350;
			break;
		default:
			System.out.println("opção invalida");

		}
		System.out.println("total de calorias " + totaldecalorias);
		
		 Sobremesa = receba.nextInt();
		 System.out.println("Escolha uma Sobremesa");
		 System.out.println ("1- Abacaxi"); 
		 System.out.println ("2- Sorvete Diet");
		 System.out.println ("3- Mouse Diet"); 
		 System.out.println("4- Mouse Chocolate ");
		 
		 switch (Sobremesa) {
			case 1:
				totaldecalorias += 75;
				break;
			case 2:
				totaldecalorias += 110;
				break;
			case 3:
				totaldecalorias += 170;
				break;
			case 4:
				totaldecalorias += 2000;
				break;
			default:
				System.out.println("opção invalida");
	
		 }
		 System.out.println("total de calorias " + totaldecalorias);

		 
		 
		 bebida = receba.nextInt();
		 System.out.println("Escolha uma Bebida");
		 System.out.println ("1- Chá"); 
		 System.out.println ("2- Suco de Laranja");
		 System.out.println ("3- Suco de melão"); 
		 System.out.println("4-  Refrigerante diet");
		 
		 switch (Sobremesa) {
			case 1:
				totaldecalorias += 20;
				break;
			case 2:
				totaldecalorias += 70;
				break;
			case 3:
				totaldecalorias += 100;
				break;
			case 4:
				totaldecalorias += 65;
				break;
			default:
				System.out.println("opção invalida");
	
		  } 

	}

}
