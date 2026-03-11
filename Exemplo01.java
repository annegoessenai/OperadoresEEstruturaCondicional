package aulaCondicional;

import java.util.Scanner;

public class Exemplo01 {

	public static void main(String[] args) {
		Scanner ler = new Scanner (System.in);
		int numero;
		
		System.out.print("Informe o número: ");
		numero= ler.nextInt( );
		
		if (numero > 10) {
			System.out.println("O número é maior q 10");
		}
		ler.close();
	}

}
