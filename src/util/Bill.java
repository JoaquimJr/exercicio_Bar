package util;

public class Bill {

	public static final String MESAGE = "Isento de Couvert";
	public static final double VALOR_DO_COUVERT = 4.0;
	public static final double PRECO_DO_SOFT_DRINK = 3.0;
	public static final double INGRESSO_HOMEM = 10.0;
	public static final double INGRESSO_MULHER = 8.0;
	public static final double PRECO_BEER = 5.0;
	public static final double PRECO_BARBECUE = 7.0;
	public static final double COBRANCA_DE_COUVERT = 30.0;
	
	public static double feeding(int beer, int softDrink, int barbecue) {
		return PRECO_BEER * beer + PRECO_DO_SOFT_DRINK * softDrink + PRECO_BARBECUE * barbecue;
	}
	
	public static double couvert(double valorConsumido) {
		if(valorConsumido <= COBRANCA_DE_COUVERT) {
			return VALOR_DO_COUVERT;
		}
		else {
			return 0.0;
		}
	}
	
	public static double ticket(char sexo) {
		if (sexo == 'M') {
			return INGRESSO_HOMEM;
		}
		else if (sexo == 'F') {
			return INGRESSO_MULHER;
		}
		else {
			return 0.0;
		}
	}
	
	public static double totalPgt(double valorConsumido, double pgtCouvert, double pgtTicket) {
		return valorConsumido + pgtCouvert + pgtTicket;
	}
}
