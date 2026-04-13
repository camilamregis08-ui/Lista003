package Pct13;

import java.util.Scanner;

public class Ex0013 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		  Scanner sc = new Scanner(System.in);

	        System.out.print("Digite o primeiro lado: ");
	        int a = sc.nextInt();

	        System.out.print("Digite o segundo lado: ");
	        int b = sc.nextInt();

	        System.out.print("Digite o terceiro lado: ");
	        int c = sc.nextInt();

	        String tipo = (a == b && b == c) ? "Equilátero"
	                     : (a == b || a == c || b == c) ? "Isósceles"
	                     : "Escaleno";

	        System.out.println("Tipo do triângulo: " + tipo);

	        sc.close();	
		
		
		
	}

}
