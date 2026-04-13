package Pct09;

import java.util.Scanner;

public class Ex009 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		
		try (Scanner receba = new Scanner(System.in)) {
			{

				int num;

				System.out.print("digite um numero: ");
				num = receba.nextInt();

				String resp = (num >= 10 && num <= 50) ? "dentro do intervalo" : "fora do intervalo";

				System.out.println(resp);
}
		}


	}
}
	  
		
		
	

	
	


