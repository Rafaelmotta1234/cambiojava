package entities;

public class Currency {
	public static final double IOF = 0.06;

	public static double convert(double dollarPrice, double amountDollar ) {
		double total = dollarPrice * amountDollar;
		return total + (total * IOF);
	}

}
