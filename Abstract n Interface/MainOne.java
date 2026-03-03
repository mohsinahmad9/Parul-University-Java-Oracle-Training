// Abstract class
abstract class CurrencyConverter {
    abstract double convert(double amount);
}

// Converts USD to EUR
class USDConverter extends CurrencyConverter {
    private static final double USD_TO_EUR = 0.84;

    @Override
    double convert(double amount) {
        return amount * USD_TO_EUR;
    }
}

// Converts EUR to USD
class EURConverter extends CurrencyConverter {
    private static final double EUR_TO_USD = 1.19;

    @Override
    double convert(double amount) {
        return amount * EUR_TO_USD;
    }
}

// Test class
public class MainOne {
    public static void main(String[] args) {
        CurrencyConverter usdToEur = new USDConverter();
        CurrencyConverter eurToUsd = new EURConverter();

        double usdAmount = 100;
        double eurAmount = 100;

        double convertedToEur = usdToEur.convert(usdAmount);
        double convertedToUsd = eurToUsd.convert(eurAmount);

        System.out.println(usdAmount + " USD = " + convertedToEur + " EUR");
        System.out.println(eurAmount + " EUR = " + convertedToUsd + " USD");
    }
}