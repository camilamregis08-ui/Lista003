package Pct02;

import java.util.Scanner;

public class Ex002 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		Scanner receba = new Scanner (System.in);
		Double altura,peso,IMC;
		
		System.out.println("Informe sua altura");
			altura = receba.nextDouble();
			
		System.out.println("Informe seu peso");
			peso = receba.nextDouble();
			
			IMC = peso/(altura * altura);
				
			if (IMC < 18.5) {
				System.out.println("Abaixo do Peso ");
			} else if (IMC >= 18.5 && IMC <25) {
	        	     System.out.println(" Peso Normal");
		    } else if (IMC >= 25 && IMC <30) {
	          System.out.println(" Sobrepesso");
	        } else if (IMC >= 30 && IMC < 40){ 
	          System.out.println(" Obesidade");
	        } else {
	        	System.out.println(" Obesidade Morbida");
	 

	        }
		}
	

	        
	        
	        	     
	        	     
		
		


		
		
		
		
		
		
		
		
	}


