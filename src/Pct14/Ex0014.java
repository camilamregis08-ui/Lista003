package Pct14;

import java.util.Scanner;

public class Ex0014 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		  Scanner sc = new Scanner(System.in);

	        System.out.print("Digite o valor do produto: ");
	        double valor = sc.nextDouble();

	        System.out.print("Digite a quantidade: ");
	        int quantidade = sc.nextInt();

	        System.out.print("Digite o percentual de IPI (%): ");
	        double ipi = sc.nextDouble();

	        // Valor sem imposto
	        double totalSemImposto = valor * quantidade;

	        // Usando ternário (caso queira garantir que o IPI seja válido)
	        double totalComImposto = (ipi > 0) 
	                ? totalSemImposto + (totalSemImposto * ipi / 100)
	                : totalSemImposto;

	        System.out.println("Total sem imposto: R$ " + totalSemImposto);
	        System.out.println("Total com IPI: R$ " + totalComImposto);

	        sc.close();
	    }	
		
			}


