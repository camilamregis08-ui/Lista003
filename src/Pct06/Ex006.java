package Pct06;

import java.util.Scanner;

public class Ex006 {

	public static void main(String[] args, Scanner sc) {
		// TODO Auto-generated method stub

		Scanner receba = new Scanner (System.in) ;
		
		Double num1, num2, resultado;
        char operaçoes;

        System.out.print("Digite o primeiro número: ");
       
		num1 =sc.nextDouble();

        System.out.print("Digite o segundo número: ");
        num2 = sc.nextDouble();

        System.out.print("Digite a operação: ");
        operaçoes = sc.next().charAt(0);

        switch (operaçoes) {
            case '+':
                resultado = num1 + num2;
                System.out.println("Resultado: " + resultado);
                break;

            case '-':
                resultado = num1 - num2;
                System.out.println("Resultado: " + resultado);
                break;

            case '*':
                resultado = num1 * num2;
                System.out.println("Resultado: " + resultado);
                break;

            case '/':
                if (num2 != 0) {
                    resultado = num1 / num2;
                    System.out.println("Resultado: " + resultado);
                } else {
                    System.out.println("Erro: divisão por zero!");
                }
                break;

            default:
                System.out.println("Operação inválida!");
        }

        sc.close();
    }


		
		
		
	}


