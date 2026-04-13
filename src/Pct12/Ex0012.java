package Pct12;

import java.util.Scanner;

public class Ex0012 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		
		  Scanner sc = new Scanner(System.in);

	        System.out.print("Digite um número: ");
	        int num = sc.nextInt();

	        String resultado = (num % 3 == 0 && num % 5 == 0) ? "Múltiplo de 3 e 5"
	                         : (num % 3 == 0) ? "Apenas múltiplo de 3"
	                         : (num % 5 == 0) ? "Apenas múltiplo de 5"
	                         : "Não é múltiplo de 3 nem de 5";

	        System.out.println(resultado);

	        sc.close();
		
		
		
		
	}

}
