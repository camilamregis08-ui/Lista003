package Pct08;

import java.util.Scanner;

public class Ex008 {

	public static void main(String[] args) {
		
		  Scanner sc = new Scanner(System.in);
		    String Usuario;
		    String senha;

		    System.out.println("Digite seu Usuario");
		    Usuario = sc.nextLine();

		    System.out.println("Digite sua senha");
		    senha = sc.nextLine();

		    if (Usuario.equals("admin") && senha.equals("123")) {
		      System.out.println("acesso permitido");
		    } else {
		      System.out.println("acesso negado");
		    }
		    sc.close();
		  }
		
	}


