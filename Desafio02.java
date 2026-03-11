package aulaCondicional;

import java.util.Scanner;

public class Desafio02 {

	public static void main(String[] args) {
		
//variaveis
		Scanner ler = new Scanner (System.in);
		int domingo = 1;
		int segunda = 2;
		int terça = 3;
		int quarta = 4;
		int quinta = 5;
		int sexta = 6;
		int sabado = 7;
		int dia;
		
//processo
		System.out.print("Informe o número do dia da semana (1-7): ");
		dia= ler.nextInt( );
		
		if (dia == 1){
			System.out.println("O dia da semana é Domingo");
		}
		if (dia == 2){
			System.out.println("O dia da semana é Segunda-feira");
		}
		if (dia == 3){
			System.out.println("O dia da semana é Terça-feira");
		}
		if (dia == 4){
			System.out.println("O dia da semana é Quarta-feira");
		}
		if (dia == 5){
			System.out.println("O dia da semana é Quinta-feira");
		}
		if (dia == 6){
			System.out.println("O dia da semana é Sexta-feira");
		}
		if (dia == 7){
			System.out.println("O dia da semana é Sábado");
		}
		else {
			System.out.println("Dia inválido");
		}
	}

}
