package aulaCondicional;

import java.util.Scanner;

public class Desafio03 {

	public static void main(String[] args) {

//Variáveis
		
		Scanner ler = new Scanner (System.in);
		int janeiro = 1;
		int fevereiro = 2;
		int março = 3;
		int abril = 4;
		int maio = 5;
		int junho = 6;
		int julho = 7;
		int agosto = 8;
		int setembro = 9;
		int outubro = 10;
		int novembro = 11;
		int dezembro = 12;
		int mês;
		
//Processo
		
		System.out.print("Informe o número do mês (1-12): ");
		mês= ler.nextInt( );
		
		if (mês == 1){
			System.out.println("O mês é Janeiro");
		}
		else if (mês == 2){
			System.out.println("O mês é Fevereiro");
		}
		else if (mês == 3){
			System.out.println("O mês é Março");
		}
		else if (mês == 4){
			System.out.println("O mês é Abril");
		}
		else if (mês == 5){
			System.out.println("O mês é Maio");
		}
		else if (mês == 6){
			System.out.println("O mês é Junho");
		}
		else if (mês == 7){
			System.out.println("O mês é Julho");
		}
		else if (mês == 8){
			System.out.println("O mês é Agosto");
		}
		else if (mês == 9){
			System.out.println("O mês é Setembro");
		}
		else if (mês == 10){
			System.out.println("O mês é Outubro");
		}
		else if (mês == 11){
			System.out.println("O mês é Novembro");
		}
		else if (mês == 12){
			System.out.println("O mês é Dezembro");
		}
		else {
			System.out.println("Esse mês é inválido");
		}

	}

}
