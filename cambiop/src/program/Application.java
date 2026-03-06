package program;

import java.util.Locale;
import java.util.Scanner;
import entities.Currency;

public class Application {


	public static void main(String[] args) {
		Locale.setDefault(Locale.US);
	
		Scanner sc = new Scanner(System.in);
		 System.out.print("What is the dollar price? ");
	     double dollarPrice = sc.nextDouble();
	     
	     System.out.print("How many dollars will be bought? ");
	     double amountDollar = sc.nextDouble();
	     
	     double result = Currency.convert(dollarPrice, amountDollar);

	     System.out.printf("Amount to be paid in reais = %.2f%n", result);

		
		sc.close();
	}

}
