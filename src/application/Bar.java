package application;

import java.util.Locale;
import java.util.Scanner;
import util.Bill;

public class Bar {

	public static void main(String[] args) {
		
		Locale.setDefault(Locale.US);
		Scanner sc = new Scanner(System.in);
		
		int beer = 0;
		int softDrink = 0;
		int barbecue = 0;
		char sexo = 'a';
		boolean condicao = true;
		
		while (condicao) {
			System.out.printf("Sexo: ");
			sexo = sc.next().charAt(0);
			sc.nextLine();
			sexo = Character.toUpperCase(sexo);
			
			if (Character.isLetter(sexo)) {
				if (sexo == 'F' || sexo == 'M') {
					condicao = false;
				}
			}
		}
		
		condicao = true;
		while(condicao) {
			System.out.printf("Quantidade de cervejas: ");
			beer = sc.nextInt();
			if (beer >= 0) {
				condicao = false;
			}
		}
		
		condicao = true;
		while (condicao) {
			System.out.printf("Quantidade de refrigerantes: ");
			softDrink = sc.nextInt();
			if (softDrink >= 0) {
				condicao = false;
			}
		}
		
		condicao = true;
		while (condicao) {
			System.out.printf("Quantidade de espetinhos: ");
			barbecue = sc.nextInt();
			if (barbecue >= 0) {
				condicao = false;
			}
		}
		
		double valorConsumido = Bill.feeding(beer,softDrink, barbecue);
		double pgtCouver = Bill.couvert(valorConsumido);
		double pgtTicket = Bill.ticket(sexo);
		double totalAPagar = Bill.totalPgt(valorConsumido, pgtCouver, pgtTicket);
		
		System.out.println();
		System.out.println("RELATÓRIO: ");
		System.out.printf("Consumo = R$ %.2f %n", valorConsumido);
		if (pgtCouver == 0.0) {
			System.out.println(Bill.MESAGE);
		}
		else {
			System.out.printf("Couvert = R$ %.2f %n", Bill.VALOR_DO_COUVERT);
		}
		System.out.printf("Ingresso = R$ %.2f %n%n", pgtTicket);
		System.out.printf("Valor a pagar = R$ %.2f %n", totalAPagar);
		
		sc.close();
	}
}
