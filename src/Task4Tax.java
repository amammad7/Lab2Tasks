import java.math.BigDecimal;
import java.math.RoundingMode;

public class Task4Tax {

    public static void main(String[] args) {

        // --- Using double ---
        double netPriceDouble = 9.99;
        System.out.println("Net price (double): " + netPriceDouble);

        double grossPriceDouble = netPriceDouble * 1.23;
        System.out.println("Gross price with 23% VAT (double): " + grossPriceDouble);

        double totalGrossDouble = grossPriceDouble * 10000;
        System.out.println("Total gross for 10000 pcs (double): " + totalGrossDouble);

        double totalNetDouble = totalGrossDouble / 1.23;
        System.out.println("Total net after removing VAT (double): " + totalNetDouble);

        System.out.println();

        // --- Using BigDecimal ---
        BigDecimal netPriceBD = new BigDecimal("9.99");
        System.out.println("Net price (BigDecimal): " + netPriceBD);

        BigDecimal vatRate = new BigDecimal("1.23");
        BigDecimal grossPriceBD = netPriceBD.multiply(vatRate);
        System.out.println("Gross price with 23% VAT (BigDecimal): " + grossPriceBD);

        BigDecimal totalGrossBD = grossPriceBD.multiply(new BigDecimal("10000"));
        System.out.println("Total gross for 10000 pcs (BigDecimal): " + totalGrossBD);

        BigDecimal totalNetBD = totalGrossBD.divide(vatRate, 10, RoundingMode.HALF_UP);
        System.out.println("Total net after removing VAT (BigDecimal): " + totalNetBD);

        System.out.println();
        System.out.println("Conclusion: double gives imprecise results due to floating point");
        System.out.println("errors (e.g. 99900.00000000001). BigDecimal is accurate and");
        System.out.println("should always be used for financial calculations.");
    }
}