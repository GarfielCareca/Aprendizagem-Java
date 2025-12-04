package calcular_media;

import java.util.Scanner;
import java.util.Locale;

public class calculadora {
	
	public static void main(String[] args) {
		System.out.printf("Calculadora de notas %n %n"
				+ "considere b como bimestre e o seu respectivo número \n");
		
		//Alteração do separador de decimais (ponto ~ vírgula).
		
		Locale.setDefault(Locale.US);
		
		//criação do scanner.
		
		Scanner sc =  new Scanner(System.in);
		
		//variáveis das provas de cada bimestre.
		//p =  prova.
		//B = bimestre. 
		
		double p1B1, p2B1;
		double p1B2, p2B2;
		double p1B3, p2B3;
		double p1B4, p2B4;
		
		//leitura dos dados.
		
				System.out.println("Insira a sua nota P1B1");
				
				p1B1 = sc.nextDouble();
				
				System.out.println("Insira a sua nota P2B1");
				
				p2B1 = sc.nextDouble();
				
				System.out.println("Insira a sua nota P1B2");
				
				p1B2 = sc.nextDouble();
				
				System.out.println("Insira a sua nota P2B2");
				
				p2B2 = sc.nextDouble();
				
				System.out.println("Insira a sua nota P1B3");
				
				p1B3 = sc.nextDouble();
				
				System.out.println("Insira a sua nota P2B3");
				
				p2B3 = sc.nextDouble();
				
				System.out.print("Insira a sua nota P1B4");
				
				p1B4 = sc.nextDouble();
				
				System.out.println("Insira a sua nota P2B4");
				
				p2B4 = sc.nextDouble();
		
		//varíaveis da média de cada bimestre.
		//na minha instituição de ensino o 4*bimestre tem peso 2.
		//b = bimestre.
		
		double b1 = (p1B1 + p2B1) / 2;
		double b2 = (p1B2 + p2B2) / 2;
		double b3 = (p1B3 + p2B3) / 2;
		double b4 = ((p1B4 + p2B4) / 2) * 2;
		
		//retorno dos resultados de cada bimestre.
		
		System.out.printf("Os resultados dos seus bimestres são: \n"
				+ "%.2f\n, \n %.2f\n, \n %.2f\n, \n %.2f\n.", b1, b2, b3, b4);
		
		//Criação da média geral.
		
		double mediaGeral = (b1 + b2 + b3 + b4) / 4;
		
		//Retorno da média geral.
		
		System.out.printf("A sua média geral é: \n %.2f\n", mediaGeral);
		
		//Validação de situação do aluno
		
		double validacaoAno = mediaGeral;
		
		if (validacaoAno >= 6.0) {
			System.out.println("Parabéns você passou");
		}
		
		else { 
			System.out.println("você reprovou de ano");
		}
		
		//fechamento do scanner.
		
		sc.close();
	}

}
